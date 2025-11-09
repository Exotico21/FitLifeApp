package com.fitlife.fitlifeapp.viewmodel

/**
 * Define los estados posibles para la UI de Login. (IE3.4)
 */
sealed class AuthUiState {
    object Idle : AuthUiState() // Estado inicial o de reposo
    object Loading : AuthUiState() // Mostrando spinner o "cargando"
    object Success : AuthUiState() // Login exitoso, se debe navegar
    data class Error(val message: String) : AuthUiState() // Error, mostrando mensaje
}

