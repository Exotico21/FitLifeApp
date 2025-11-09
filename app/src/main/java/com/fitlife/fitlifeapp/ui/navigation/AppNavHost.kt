package com.fitlife.fitlifeapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.fitlife.fitlifeapp.AppContainer
import com.fitlife.fitlifeapp.ui.screens.LoginScreen
// Importaremos HomeScreen, PlanScreen, etc., en los siguientes pasos

@Composable
fun AppNavHost(
    navController: NavHostController,
    appContainer: AppContainer
) {
    // Definimos el punto de inicio. Podríamos revisar si hay token aquí para ir a Home o Login.
    NavHost(
        navController = navController,
        startDestination = AppScreens.Login.route // Asumimos Login por defecto
    ) {

        // LOGIN SCREEN (IE3.3, IE3.4)
        composable(AppScreens.Login.route) {
            LoginScreen(
                authRepository = appContainer.authRepository, // Pasamos el repositorio
                onLoginSuccess = {
                    // Si el login es exitoso, navegamos a Home y limpiamos la pila (IE3.2)
                    navController.navigate(AppScreens.Home.route) {
                        popUpTo(AppScreens.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // HOME SCREEN (IE3.2 - Contendrá el Bottom Navigation)
        composable(AppScreens.Home.route) {
            // Aquí iría tu HomeScreen, que contendrá las otras pantallas
            // Por ahora, solo un placeholder:
            // HomeScreen(navController = navController)
        }

        // ... otras rutas
    }
}

