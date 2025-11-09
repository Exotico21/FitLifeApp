package com.fitlife.fitlifeapp.ui.navigation

sealed class AppScreens(val route: String) {
    // 1. Pantallas de Autenticación
    object Login : AppScreens("login_screen")
    object Register : AppScreens("register_screen") // Opcional, pero bueno tenerlo

    // 2. Pantallas de la aplicación principal (después del login)
    object Home : AppScreens("home_screen") // Este será nuestro NavHost principal

    // Rutas para la Bottom Navigation (sub-rutas de Home)
    object Plan : AppScreens("plan_route")
    object Nutrition : AppScreens("nutrition_route")
    object Profile : AppScreens("profile_route")
}

