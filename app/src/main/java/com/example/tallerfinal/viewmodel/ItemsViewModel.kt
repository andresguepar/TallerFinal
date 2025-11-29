package com.example.tallerfinal.viewmodel

import com.example.tallerfinal.model.Item
import kotlinx.coroutines.flow.Flow

interface ItemsViewModel {
    val items: Flow<List<Item>>
    fun addItem(title: String)
    fun deleteItem(item: Item)
}
