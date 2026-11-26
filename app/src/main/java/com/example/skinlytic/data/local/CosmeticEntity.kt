package com.example.skinlytic.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "cosmetics")
data class CosmeticEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val brand: String,
    val date: Date, // Revisar
    val step: String,
    val composition: String,
    val isDaytime: Boolean = true

)