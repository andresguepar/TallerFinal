package com.example.tallerfinal.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ItemViewModel : ViewModel() {
    private val _items = MutableStateFlow<List<String>>(emptyList())
    val items: StateFlow<List<String>> = _items

    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count

    init {
        // Initialize with some dummy data for demonstration
        viewModelScope.launch {
            _items.value = listOf("Task 1", "Task 2", "Task 3")
            _count.value = _items.value.size
        }
    }
}
