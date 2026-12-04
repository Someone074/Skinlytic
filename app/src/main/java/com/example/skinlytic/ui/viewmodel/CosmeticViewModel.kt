package com.example.skinlytic.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skinlytic.data.repository.CosmeticRepository
import com.example.skinlytic.data.local.CosmeticEntity
import com.example.skinlytic.data.local.CosmeticMockData
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class CosmeticViewModel(private val repository: CosmeticRepository) : ViewModel() {

    // Conversión automática del Flow de Room en StateFlow reactivo para Compose
    val CosmeticsList: StateFlow<List<CosmeticEntity>> = repository.allCosmetics // Revisar
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val CosmeticsDayList: StateFlow<List<CosmeticEntity>> = repository.allCosmeticsDay
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val CosmeticsNightList: StateFlow<List<CosmeticEntity>> = repository.allCosmeticsNight
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addCosmetic(name: String, stepName: String, openingDate: Long, paoMonths: Int,
                    step: Int, composition: String, isDaytime: Boolean) {
        viewModelScope.launch {
            val new = CosmeticEntity(
                name = name,
                stepName = stepName,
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

    fun deleteCosmetic(id: Int) {
        viewModelScope.launch {
            val cosmeticToDelete = CosmeticEntity(
                id = id,
                name = "",
                stepName = "",
                openingDate = 0L,
                paoMonths = 0,
                step = 0,
                composition = "",
                isDaytime = true
            )
            repository.delete(cosmeticToDelete)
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

        return Pair(formattedDate, isExpired)
    }

    suspend fun getCosmeticById(id: Int): CosmeticEntity? { return repository.obtainById(id) }

    fun updateCosmetic(id: Int, name: String, stepName: String, openingDate: Long, paoMonths: Int,
                       step: Int, composition: String, isDaytime: Boolean
    ) {
        viewModelScope.launch {
            val updatedCosmetic = CosmeticEntity(
                id = id,
                name = name,
                stepName = stepName,
                openingDate = openingDate,
                paoMonths = paoMonths,
                step = step,
                composition = composition,
                isDaytime = isDaytime
            )
            repository.update(updatedCosmetic)
        }
    }

    fun seedSampleCosmeticsIfEmpty() {
        viewModelScope.launch {
            val currentCosmetics = repository.allCosmetics.first()
            if (currentCosmetics.isEmpty()) {
                CosmeticMockData.sampleCosmetics().forEach { cosmetic ->
                    repository.insert(cosmetic)
                }
            }
        }
    }
}