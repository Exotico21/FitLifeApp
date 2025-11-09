package com.fitlife.fitlifeapp.data.remote

import com.fitlife.fitlifeapp.data.local.DataStoreManager
import com.fitlife.fitlifeapp.utils.Constants
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Esta clase se encarga de proveer la instancia de Retrofit y el ApiService.
class RetrofitClient(dataStoreManager: DataStoreManager) {

    private val authInterceptor = AuthInterceptor(dataStoreManager)

    // 1. El Interceptor de Logging para ver peticiones/respuestas en Logcat
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY // Muestra todo el JSON
    }

    // 2. El Cliente OkHttp, que usa el AuthInterceptor y el Logger
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor) // Interceptor para inyectar el token JWT
        .addInterceptor(loggingInterceptor) // Interceptor para debug (IE3.8: Logs)
        .build()

    // 3. Creación de la instancia de Retrofit
    private val retrofit = Retrofit.Builder()
        .baseUrl(Constants.BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // 4. Exponemos el ApiService para que los Repositorios puedan usarlo
    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}