package com.example.skinlytic.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "cosmetics")
data class CosmeticEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val openingDate: Long,
    val paoMonths: Int,
    val step: Int,
    val stepName: String,
    val composition: String,
    val isDaytime: Boolean = true

)