package com.fitlife.fitlifeapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fitlife.fitlifeapp.data.remote.dto.UserDto
import com.fitlife.fitlifeapp.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Estados para la pantalla de Perfil (IE3.4)
 */
sealed class ProfileUiState {
    object Loading : ProfileUiState()
    data class Success(val user: UserDto) : ProfileUiState()
    data class Error(val message: String) : ProfileUiState()
}

class ProfileViewModel(
    private val userRepository: UserRepository,
    // 👈 Recibe DataStoreManager
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    // ... uiState (se queda igual)

    // 👈 Nuevo StateFlow para la URI de la foto
    private val _profileImageUri = MutableStateFlow<String?>(null)
    val profileImageUri: StateFlow<String?> = _profileImageUri.asStateFlow()

    init {
        // ... fetchProfile()
        // 👈 Inicia la observación de la URI
        viewModelScope.launch {
            dataStoreManager.getProfileImageUriFlow().collect { uri ->
                _profileImageUri.value = uri
            }
        }
    }

    // 👈 Nuevo método para guardar la URI
    fun updateProfileImageUri(uri: String) {
        viewModelScope.launch {
            dataStoreManager.saveProfileImageUri(uri)
        }
        // Nota: Si quisieras subirla al backend, lo harías aquí con el userRepository.
    }
}

