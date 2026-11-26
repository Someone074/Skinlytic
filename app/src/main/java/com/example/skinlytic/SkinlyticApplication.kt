package com.example.skinlytic

import android.app.Application
import com.example.skinlytic.data.repository.CosmeticRepository
import com.example.skinlytic.data.local.AppDatabase

class SkinlyticApplication : Application() {

    // Solo se crea la BD cuando se acceda a ella por primera vez
    val modelbase by lazy { AppDatabase.getDatabase(this) }

    // Se crea el repositorio cuando se necesite, recibiendo el DAO de la BD perezosa
    val repository by lazy { CosmeticRepository(modelbase.cosmeticDao()) }
}