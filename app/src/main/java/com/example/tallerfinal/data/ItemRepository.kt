package com.example.tallerfinal.data

import com.example.tallerfinal.data.local.ItemDao
import com.example.tallerfinal.data.local.ItemEntity
import kotlinx.coroutines.flow.Flow

interface ItemRepository {
    fun getItems(): Flow<List<ItemEntity>>
    suspend fun add(title: String)
    suspend fun remove(item: ItemEntity)
}

class ItemRepositoryImpl(private val dao: ItemDao) : ItemRepository {
    override fun getItems(): Flow<List<ItemEntity>> = dao.getAll()
    override suspend fun add(title: String) {
        if (title.isNotBlank()) dao.insert(ItemEntity(title = title.trim()))
    }
    override suspend fun remove(item: ItemEntity) = dao.delete(item)
}
