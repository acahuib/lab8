package com.example.recetarioapp.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val DATASTORE_NAME = "settings"

val Context.dataStore by preferencesDataStore(name = DATASTORE_NAME)

object ThemePreference {
    private val THEME_KEY = booleanPreferencesKey("dark_mode")

    suspend fun saveTheme(context: Context, isDarkMode: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[THEME_KEY] = isDarkMode
        }
    }

    fun getTheme(context: Context): Flow<Boolean> {
        return context.dataStore.data.map { prefs ->
            prefs[THEME_KEY] ?: false
        }
    }
}
