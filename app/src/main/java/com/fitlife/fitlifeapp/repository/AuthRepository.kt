package com.fitlife.fitlifeapp.repository

import com.fitlife.fitlifeapp.data.local.DataStoreManager
import com.fitlife.fitlifeapp.data.remote.ApiService
import com.fitlife.fitlifeapp.data.remote.dto.LoginRequest
import com.fitlife.fitlifeapp.data.remote.dto.LoginResponse
import java.io.IOException
import retrofit2.HttpException

class AuthRepository(
    private val apiService: ApiService,
    private val dataStoreManager: DataStoreManager
) {

    /**
     * Intenta iniciar sesión y persiste el token si es exitoso.
     * @return LoginResponse si tiene éxito, o lanza una excepción.
     */
    suspend fun login(request: LoginRequest): LoginResponse {
        return try {
            // 1. Llamar a la API
            val response = apiService.login(request)

            // 2. Si el login es exitoso, guardar el token (IE3.6)
            dataStoreManager.saveAccessToken(response.token)

            // 3. Retornar la respuesta
            response

        } catch (e: HttpException) {
            // Manejo de errores HTTP (ej: 401 Unauthorized, 404 Not Found)
            // Se puede leer el cuerpo del error si es necesario
            throw Exception("Error de servidor: ${e.code()}")

        } catch (e: IOException) {
            // Manejo de errores de red (ej: Sin conexión a internet) (IE3.4: Manejo de error)
            throw Exception("Error de red. Verifica tu conexión.")
        }
    }

    // Método para manejar el Logout (limpia el token localmente)
    suspend fun logout() {
        dataStoreManager.clearSession()
    }
}

