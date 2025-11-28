package com.example.tallerfinal.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tallerfinal.data.ItemRepository
import com.example.tallerfinal.data.ItemRepositoryImpl
import com.example.tallerfinal.data.local.AppDatabase
import com.example.tallerfinal.data.local.ItemEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ItemViewModel(app: Application) : AndroidViewModel(app) {
    private val repository: ItemRepository by lazy {
        val db = AppDatabase.getInstance(app)
        ItemRepositoryImpl(db.itemDao())
    }

    val items = repository
        .getItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun addItem(title: String) = viewModelScope.launch {
        repository.add(title)
    }

    fun deleteItem(item: ItemEntity) = viewModelScope.launch {
        repository.remove(item)
    }
}
