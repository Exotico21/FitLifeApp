package com.fitlife.fitlifeapp

import androidx.lifecycle.ViewModel
import com.fitlife.fitlifeapp.data.local.DataStoreManager // Importa DataStoreManager
// ... otros imports

class ViewModelFactory(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository,
    private val dataStoreManager: DataStoreManager // Agregado
) : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(LoginViewModel::class.java) ->
                LoginViewModel(authRepository) as T
            modelClass.isAssignableFrom(ProfileViewModel::class.java) ->
                // 👈 Inyección de las dependencias
                ProfileViewModel(userRepository, dataStoreManager) as T
            // ... agrega otros ViewModels aquí
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}

