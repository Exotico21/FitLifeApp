package com.fitlife.fitlifeapp.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.fitlife.fitlifeapp.repository.UserRepository
import com.fitlife.fitlifeapp.viewmodel.ProfileUiState
import com.fitlife.fitlifeapp.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(userRepository: UserRepository) {

    // Necesitamos la fábrica para el ProfileViewModel también
    val viewModel: ProfileViewModel = viewModel(
        factory = ViewModelFactory(userRepository) // Reutilizamos la fábrica simple
    )
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Mi Perfil", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(32.dp))

        // GESTIÓN DE ESTADO (IE3.4)
        when (uiState) {

            ProfileUiState.Loading -> {
                // Estado de Carga
                CircularProgressIndicator(modifier = Modifier.size(48.dp))
                Text("Cargando perfil...")
            }

            is ProfileUiState.Error -> {
                // Estado de Error
                val errorMsg = (uiState as ProfileUiState.Error).message
                ErrorView(errorMsg, onRetry = viewModel::fetchProfile)
            }

            is ProfileUiState.Success -> {
                // Estado de Éxito
                val user = (uiState as ProfileUiState.Success).user
                ProfileContentView(user = user)
            }
        }
    }
}

// Sub-Composable para mostrar el perfil cuando la carga es exitosa
@Composable
fun ProfileContentView(user: com.fitlife.fitlifeapp.data.remote.dto.UserDto) {
    // ⚠️ Aquí es donde se agregará la lógica de la foto de perfil (Paso 9 - Recurso Nativo)

    AsyncImage(
        model = user.profileImageUrl ?: "https://via.placeholder.com/150",
        contentDescription = "Foto de Perfil",
        modifier = Modifier
            .size(150.dp)
            .clip(CircleShape),
        contentScale = ContentScale.Crop
    )

    Spacer(Modifier.height(16.dp))

    Text(user.name, style = MaterialTheme.typography.headlineSmall)
    Text(user.email, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    Spacer(Modifier.height(32.dp))

    // Aquí iría el botón para cambiar la foto (Paso 9)
    // Aquí iría la información del Plan (si la hubiese)
}

// Vista de error reutilizable (IE3.4)
@Composable
fun ProfileScreen(appContainer: AppContainer) { // Cambiamos la dependencia a AppContainer

    // Creamos la fábrica para inyectar todas las dependencias
    val viewModel: ProfileViewModel = viewModel(
        factory = ViewModelFactory(
            appContainer.authRepository,
            appContainer.userRepository,
            appContainer.dataStoreManager // Usar el DataStoreManager del contenedor
        )
    )

}

