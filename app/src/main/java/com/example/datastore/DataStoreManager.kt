package com.example.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.datastore.ui.theme.Red
import kotlinx.coroutines.flow.map

//Jetpack DataStore — современная, асинхронная и потокобезопасная альтернатива SharedPreferences.

private val Context.datastore: DataStore<Preferences> by preferencesDataStore("data_store")

class DataStoreManager(val context: Context) {
    suspend fun saveSettings(settingsData: SettingsData)
    {
        context.datastore.edit { pref ->
            pref [intPreferencesKey("text_size")] = settingsData.textSize
            pref [longPreferencesKey("bg_color")] = settingsData.bgColor
        }
    }

    fun getSettings() = context.datastore.data.map { pref ->
        return@map SettingsData(
        pref [intPreferencesKey("text_size")] ?: 40,
        pref [longPreferencesKey("bg_color")] ?: Red.value.toLong()
        )
    }
}