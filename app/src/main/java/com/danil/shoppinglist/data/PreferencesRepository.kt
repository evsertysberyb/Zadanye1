package com.danil.shoppinglist.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.danil.shoppinglist.model.ShoppingItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class PreferencesRepository(private val context: Context) {

    companion object {
        private val IS_DARK_THEME = booleanPreferencesKey("is_dark_theme")
        private val SHOPPING_LIST = stringPreferencesKey("shopping_list")
    }

    val isDarkTheme: Flow<Boolean> = context.dataStore.data
        .map { it[IS_DARK_THEME] ?: false }

    val shoppingList: Flow<List<ShoppingItem>> = context.dataStore.data
        .map { prefs ->
            prefs[SHOPPING_LIST]?.let {
                Json.decodeFromString<List<ShoppingItem>>(it)
            } ?: emptyList()
        }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.dataStore.edit { it[IS_DARK_THEME] = enabled }
    }

    suspend fun saveShoppingList(items: List<ShoppingItem>) {
        context.dataStore.edit {
            it[SHOPPING_LIST] = Json.encodeToString(items)
        }
    }
}