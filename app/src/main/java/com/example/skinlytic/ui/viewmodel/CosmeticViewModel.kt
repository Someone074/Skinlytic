package com.example.skinlytic.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skinlytic.data.repository.CosmeticRepository
import com.example.skinlytic.data.local.CosmeticEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Date

class CosmeticViewModel(private val repository: CosmeticRepository) : ViewModel() {

    // Conversión automática del Flow de Room en StateFlow reactivo para Compose
    val CosmeticsList: StateFlow<List<CosmeticEntity>> = repository.allCosmetics
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addCosmetic(name: String, brand: String, date: Date, step: String, composition: String, isDaytime: Boolean) {
        viewModelScope.launch {
            val new = CosmeticEntity(
                name = name,
                brand = brand,
                date = date,
                step = step,
                composition = composition,
                isDaytime = isDaytime
            )
            repository.insert(new)
            // Notificación del cambio sin llamadas a recargar
        }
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