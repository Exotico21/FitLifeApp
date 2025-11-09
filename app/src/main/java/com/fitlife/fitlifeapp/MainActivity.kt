package com.fitlife.fitlifeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.fitlife.fitlifeapp.data.local.DataStoreManager // Ya no necesitas estas instancias aquí
import com.fitlife.fitlifeapp.data.remote.RetrofitClient // ^^^^^^^^^^^^^^^^^^^^^^^^^^^

// Declarar el contenedor
lateinit var appContainer: AppContainer

class MainActivity : ComponentActivity() {

    lateinit var appContainer: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        appContainer = DefaultAppContainer(applicationContext)

        setContent {
            FitLifeAppTheme { // Usa el tema generado por Compose (IE3.1)
                val navController = rememberNavController() // Controlador de navegación

                AppNavHost(
                    navController = navController,
                    appContainer = appContainer // Pasamos el contenedor
                )
            }
        }
    }
}