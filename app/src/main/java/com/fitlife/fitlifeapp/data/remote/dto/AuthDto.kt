package com.fitlife.fitlifeapp.data.remote.dto

import com.google.gson.annotations.SerializedName

// Petición de inicio de sesión
data class LoginRequest(
    val email: String,
    val password: String
)

// Respuesta de inicio de sesión
data class LoginResponse(
    // El token JWT es crucial. Asegúrate de que el nombre 'token' coincida con tu backend.
    val token: String,
    @SerializedName("user_id") // Usa SerializedName si el nombre JSON es diferente
    val userId: Int,
    val message: String
)

