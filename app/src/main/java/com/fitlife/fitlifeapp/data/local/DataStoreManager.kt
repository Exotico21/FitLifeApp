package com.fitlife.fitlifeapp.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

// Extensión para crear el DataStore. Esto lo hace un Singleton seguro.
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "fitlife_session")

class DataStoreManager(private val context: Context) {

    // 1. Definir la clave para el Token JWT
    companion object {
        val ACCESS_TOKEN_KEY = stringPreferencesKey("access_token")
        // 👈 Nueva clave para la URI de la foto
        val PROFILE_IMAGE_URI_KEY = stringPreferencesKey("profile_image_uri")
    }

// ... (agrega estos dos nuevos métodos al final de la clase)

    /**
     * Guarda la URI local de la foto de perfil.
     */
    suspend fun saveProfileImageUri(uri: String) {
        context.dataStore.edit { preferences ->
            preferences[PROFILE_IMAGE_URI_KEY] = uri
        }
    }

    /**
     * Recupera la URI de la foto de perfil.
     */
    fun getProfileImageUriFlow() = context.dataStore.data
        .map { preferences ->
            preferences[PROFILE_IMAGE_URI_KEY]
        }

    /**
     * Limpia la sesión. Llamado al hacer logout.
     */
    suspend fun clearSession() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}