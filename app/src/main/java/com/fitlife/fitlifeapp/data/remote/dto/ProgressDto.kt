package com.fitlife.fitlifeapp.data.remote.dto

// Petición para registrar nuevo progreso
data class ProgressRequest(
    val weight: Double,
    val measurements: String, // Ejemplo: "Cintura: 80cm, Brazo: 35cm"
    val date: String // Formato ISO 8601, e.g., "2025-11-08"
)

// Respuesta después de registrar el progreso
data class ProgressResponse(
    val id: Int,
    val message: String,
    val weight: Double,
    val date: String
)

