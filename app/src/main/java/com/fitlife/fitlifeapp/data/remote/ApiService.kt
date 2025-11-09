package com.fitlife.fitlifeapp.data.remote

import com.fitlife.fitlifeapp.data.remote.dto.LoginRequest
import com.fitlife.fitlifeapp.data.remote.dto.LoginResponse
import com.fitlife.fitlifeapp.data.remote.dto.ProgressRequest
import com.fitlife.fitlifeapp.data.remote.dto.ProgressResponse
import com.fitlife.fitlifeapp.data.remote.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    // 1. LOGIN (No requiere Token) - Para IE3.8
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    // 2. PERFIL (Requiere Token) - Para IE3.8
    @GET("users/me")
    suspend fun getMyProfile(): UserDto

    // 3. PLANES (Requieren Token) - Para IE3.8
    @GET("plans/training")
    suspend fun getTrainingPlan(): Any // Usamos 'Any' por ahora, podrías definir un TrainingPlanDto

    @GET("plans/nutrition")
    suspend fun getNutritionPlan(): Any // Usamos 'Any' por ahora, podrías definir un NutritionPlanDto

    // 4. REGISTRO DE PROGRESO (Requiere Token) - Para IE3.8
    @POST("progress")
    suspend fun postProgress(@Body request: ProgressRequest): ProgressResponse
}

