package com.example.skinlytic.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skinlytic.data.repository.CosmeticRepository
import com.example.skinlytic.data.local.CosmeticEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class CosmeticViewModel(private val repository: CosmeticRepository) : ViewModel() {

    // Conversión automática del Flow de Room en StateFlow reactivo para Compose
    val CosmeticsList: StateFlow<List<CosmeticEntity>> = repository.allCosmetics
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addCosmetic(name: String, brand: String, openingDate: Long, paoMonths: Int, step: String, composition: String, isDaytime: Boolean) {
        viewModelScope.launch {
            val new = CosmeticEntity(
                name = name,
                brand = brand,
                openingDate = openingDate,
                paoMonths = paoMonths,
                step = step,
                composition = composition,
                isDaytime = isDaytime
            )
            repository.insert(new)
            // Notificación del cambio sin llamadas a recargar
        }
    }

    fun getExpirationInfo(openingDate: Long, paoMonths: Int): Pair<String, Boolean> {
        val calendar = Calendar.getInstance().apply { // Calcula la fecha de caducidad
            timeInMillis = openingDate
            add(Calendar.MONTH, paoMonths)
        }

        val isExpired = calendar.timeInMillis < System.currentTimeMillis()
        val formatter = SimpleDateFormat("dd MMM yyyy", Locale("es", "ES"))
        val formattedDate = formatter.format(calendar.time).replace(".", "")

        // Cambio de texto por caducidad
        //val text = stringResource(if (isExpired) R.string.expired_on else R.string.expires_on, formattedDate)

        return Pair(formattedDate, isExpired)
    }

    /*
    fun conmutarFavorito(pelicula: CosmeticEntity) {
        viewModelScope.launch {
            val actualizada = pelicula.copy(esFavorita = !pelicula.esFavorita)
            repository.actualizar(actualizada)
        }
    }
     */
}