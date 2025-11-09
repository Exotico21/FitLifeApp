package com.fitlife.fitlifeapp.data.remote

import com.fitlife.fitlifeapp.data.local.DataStoreManager
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import okhttp3.Request

class AuthInterceptor(private val dataStoreManager: DataStoreManager) : Interceptor {

    // Este método se ejecuta antes de que OkHttp envíe CADA petición.
    override fun intercept(chain: Interceptor.Chain): Response {

        // 1. Obtener el token de forma síncrona/bloqueante
        // Usamos runBlocking porque Retrofit/OkHttp (Interceptor) espera un resultado inmediato.
        val token = runBlocking {
            dataStoreManager.getAccessToken()
        }

        // 2. Construir la petición original
        val originalRequest = chain.request()

        // 3. Crear una nueva petición inyectando el encabezado (Header)
        val newRequest: Request = if (token != null) {
            // Si hay token, lo adjuntamos como "Bearer <token>"
            originalRequest.newBuilder()
                .header("Authorization", "Bearer $token")
                .build()
        } else {
            // Si no hay token, enviamos la petición sin modificar (para /auth/login)
            originalRequest
        }

        // 4. Continuar el proceso de la petición con el nuevo Request
        return chain.proceed(newRequest)
    }
}

