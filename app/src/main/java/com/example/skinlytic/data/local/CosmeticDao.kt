package com.example.skinlytic.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CosmeticDao {

    // Al retornar Flow, Room notifica automáticamente cualquier cambio en la tabla
    @Query("SELECT * FROM cosmetics")
    fun obtainAll(): Flow<List<CosmeticEntity>>

    @Query("SELECT * FROM cosmetics WHERE isDaytime = 1 ORDER BY step ASC")
    fun obtainDay(): Flow<List<CosmeticEntity>>

    @Query("SELECT * FROM cosmetics WHERE isDaytime = 0 ORDER BY step ASC")
    fun obtainNight(): Flow<List<CosmeticEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(cosmetic: CosmeticEntity)

    @Update
    suspend fun update(cosmetic: CosmeticEntity)

    @Delete
    suspend fun delete(cosmetic: CosmeticEntity)

    @Query("SELECT * FROM cosmetics WHERE id = :id")
    suspend fun obtainById(id: Int): CosmeticEntity?
}