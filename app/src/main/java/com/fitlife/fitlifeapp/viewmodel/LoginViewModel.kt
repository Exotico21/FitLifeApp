package com.fitlife.fitlifeapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fitlife.fitlifeapp.data.remote.dto.LoginRequest
import com.fitlife.fitlifeapp.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val repository: AuthRepository
) : ViewModel() {

    // El estado mutable que actualizamos internamente
    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    // El estado inmutable que la UI observa (IE3.4)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    /**
     * Función principal para intentar el Login
     */
    fun login(email: String, password: String) {
        // Validación básica (IE3.3)
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = AuthUiState.Error("Email y contraseña son obligatorios.")
            return
        }

        _uiState.value = AuthUiState.Loading // Cambia a estado de carga

        viewModelScope.launch {
            try {
                val request = LoginRequest(email, password)
                repository.login(request)

                // Si llegamos aquí, fue un éxito
                _uiState.value = AuthUiState.Success

            } catch (e: Exception) {
                // Captura el error del Repositorio (red o server)
                _uiState.value = AuthUiState.Error(e.message ?: "Ocurrió un error desconocido.")
            }
        }
    }

    /**
     * Reinicia el estado después de mostrar un error o navegar.
     */
    fun resetState() {
        _uiState.value = AuthUiState.Idle
    }
}

