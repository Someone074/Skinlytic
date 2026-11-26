package com.example.skinlytic.data.repository

import com.example.skinlytic.data.local.CosmeticDao
import com.example.skinlytic.data.local.CosmeticEntity
import kotlinx.coroutines.flow.Flow

class CosmeticRepository(private val dao: CosmeticDao) {

    val allCosmetics: Flow<List<CosmeticEntity>> = dao.obtainAll()

    suspend fun insert(cosmetic: CosmeticEntity) { dao.insert(cosmetic) }
    suspend fun update(cosmetic: CosmeticEntity) { dao.update(cosmetic) }
    suspend fun delete(cosmetic: CosmeticEntity) { dao.delete(cosmetic) }
    suspend fun obtainById(id: Int): CosmeticEntity? { return dao.obtainById(id) }

}