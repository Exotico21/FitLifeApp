package com.fitlife.fitlifeapp.data.remote.dto

// Modelo de datos para el perfil del usuario (/users/me)
data class UserDto(
    val id: Int,
    val name: String,
    val email: String,
    @SerializedName("profile_image_url") // URL de la imagen del perfil
    val profileImageUrl: String?,
    @SerializedName("current_plan_id")
    val currentPlanId: Int?
)

