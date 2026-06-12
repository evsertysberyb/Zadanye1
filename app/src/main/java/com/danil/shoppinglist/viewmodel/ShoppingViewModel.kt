package com.danil.shoppinglist.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.danil.shoppinglist.data.PreferencesRepository
import com.danil.shoppinglist.model.ShoppingItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ShoppingViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = PreferencesRepository(application)

    private val _shoppingList = MutableStateFlow<List<ShoppingItem>>(emptyList())
    val shoppingList: StateFlow<List<ShoppingItem>> = _shoppingList.asStateFlow()

    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    init {
        viewModelScope.launch {
            repository.shoppingList.collect { _shoppingList.value = it }
        }
        viewModelScope.launch {
            repository.isDarkTheme.collect { _isDarkTheme.value = it }
        }
    }

    fun addItem(name: String) {
        if (name.isBlank()) return
        val updated = _shoppingList.value + ShoppingItem(name = name.trim())
        _shoppingList.value = updated
        save(updated)
    }

    fun toggleItem(item: ShoppingItem) {
        val updated = _shoppingList.value.map {
            if (it.id == item.id) it.copy(isDone = !it.isDone) else it
        }
        _shoppingList.value = updated
        save(updated)
    }

    fun deleteItem(item: ShoppingItem) {
        val updated = _shoppingList.value.filter { it.id != item.id }
        _shoppingList.value = updated
        save(updated)
    }

    fun toggleTheme() {
        viewModelScope.launch {
            repository.setDarkTheme(!_isDarkTheme.value)
        }
    }

    private fun save(items: List<ShoppingItem>) {
        viewModelScope.launch {
            repository.saveShoppingList(items)
        }
    }
}