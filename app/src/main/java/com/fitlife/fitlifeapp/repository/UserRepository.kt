package com.fitlife.fitlifeapp.repository

import com.fitlife.fitlifeapp.data.remote.ApiService
import com.fitlife.fitlifeapp.data.remote.dto.ProgressRequest
import com.fitlife.fitlifeapp.data.remote.dto.ProgressResponse
import com.fitlife.fitlifeapp.data.remote.dto.UserDto
import java.io.IOException
import retrofit2.HttpException

/**
 * Repositorio para manejar datos del usuario, perfil y progreso.
 * En proyectos grandes, esto se dividiría.
 */
class UserRepository(
    private val apiService: ApiService
) {

    /**
     * Obtiene los datos del perfil del usuario logueado. (Endpoint /users/me)
     */
    suspend fun fetchMyProfile(): Result<UserDto> {
        return try {
            val user = apiService.getMyProfile()
            Result.success(user)
        } catch (e: HttpException) {
            // Manejo de error 401: Token expirado o inválido
            Result.failure(Exception("Error ${e.code()}. Sesión expirada o inválida."))
        } catch (e: IOException) {
            // Manejo de error de red (sin conexión)
            Result.failure(Exception("Error de red. No se pudo conectar."))
        } catch (e: Exception) {
            Result.failure(Exception("Error al cargar el perfil."))
        }
    }

    /**
     * Envía el nuevo registro de progreso al backend.
     */
    suspend fun registerProgress(request: ProgressRequest): Result<ProgressResponse> {
        return try {
            val response = apiService.postProgress(request)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

