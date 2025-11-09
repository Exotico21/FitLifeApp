package com.fitlife.fitlifeapp.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fitlife.fitlifeapp.AppContainer
import com.fitlife.fitlifeapp.ui.navigation.AppScreens

data class BottomNavItem(
    val route: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val label: String
)

val bottomNavItems = listOf(
    BottomNavItem(AppScreens.Plan.route, Icons.Default.List, "Plan"),
    BottomNavItem(AppScreens.Nutrition.route, Icons.Default.Restaurant, "Nutrición"),
    BottomNavItem(AppScreens.Profile.route, Icons.Default.AccountCircle, "Perfil")
)

@Composable
fun HomeScreen(appContainer: AppContainer) {

    // NavController para la navegación interna (dentro del Home)
    val innerNavController = rememberNavController()

    Scaffold(
        bottomBar = { HomeBottomBar(innerNavController) }
    ) { paddingValues ->

        // El NavHost interno maneja la vista que se muestra según la Bottom Bar
        HomeNavGraph(
            innerNavController = innerNavController,
            appContainer = appContainer,
            modifier = Modifier.padding(paddingValues)
        )
    }
}

@Composable
fun HomeBottomBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {
        bottomNavItems.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        // Evita construir una pila de destinos si ya estás ahí
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        // Evita múltiples copias del mismo destino en la pila
                        launchSingleTop = true
                        // Restaura el estado al cambiar de pestaña
                        restoreState = true
                    }
                }
            )
        }
    }
}

@Composable
fun HomeNavGraph(
    innerNavController: NavHostController,
    appContainer: AppContainer,
    modifier: Modifier
) {
    NavHost(
        navController = innerNavController,
        startDestination = AppScreens.Plan.route, // Pantalla por defecto
        modifier = modifier
    ) {
        composable(AppScreens.Plan.route) {
            // ⚠️ En el Paso 9, crearemos PlanScreen que maneja el registro de progreso
            // Por ahora, un placeholder:
            Text("Pantalla de Plan de Entrenamiento y Progreso")
        }

        composable(AppScreens.Nutrition.route) {
            // ⚠️ En el Paso 9, crearemos NutritionScreen (ejemplo de otra API call)
            Text("Pantalla de Recomendaciones Nutricionales (API Externa)")
        }

        composable(AppScreens.Profile.route) {
            // 👈 Pantalla que usa el ProfileViewModel
            ProfileScreen(userRepository = appContainer.userRepository)
        }
    }
}

