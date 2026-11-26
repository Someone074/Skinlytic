package com.example.skinlytic.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.skinlytic.data.repository.CosmeticRepository

class CosmeticViewModelFactory(
    private val repository: CosmeticRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Validación de instanciación de CosmeticViewModel
        if (modelClass.isAssignableFrom(CosmeticViewModel::class.java)) {
            return CosmeticViewModel(repository) as T
        }
        throw IllegalArgumentException("Class ViewModel not recognised by factory: ${modelClass.name}")
    }
}