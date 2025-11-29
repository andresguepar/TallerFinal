package com.example.tallerfinal.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tallerfinal.data.ItemRepository
import com.example.tallerfinal.data.ItemRepositoryImpl
import com.example.tallerfinal.data.local.AppDatabase
import com.example.tallerfinal.model.Item
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

import com.example.tallerfinal.viewmodel.ItemsViewModel

class ItemViewModel(app: Application, private val repository: ItemRepository =
    ItemRepositoryImpl(AppDatabase.getInstance(app).itemDao())
) : AndroidViewModel(app), ItemsViewModel {

    override val items = repository
        .getItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    override fun addItem(title: String) {
        viewModelScope.launch { repository.add(title) }
    }

    override fun deleteItem(item: Item) {
        viewModelScope.launch { repository.remove(item) }
    }

    companion object {
        // Pure function suitable for local JUnit testing
        fun isValidTitle(title: String): Boolean = title.isNotBlank()
    }
}
