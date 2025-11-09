package com.fitlife.fitlifeapp.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fitlife.fitlifeapp.repository.AuthRepository
import com.fitlife.fitlifeapp.viewmodel.AuthUiState
import com.fitlife.fitlifeapp.viewmodel.LoginViewModel
import com.fitlife.fitlifeapp.viewmodel.ViewModelFactory // Usaremos una factory simple

// ⚠️ Usaremos una fábrica simple para inyectar el repositorio en el ViewModel
// Creada para este paso. Si usaras Hilt, esto sería automático.
class ViewModelFactory(private val repository: AuthRepository) : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LoginViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}


@Composable
fun LoginScreen(
    authRepository: AuthRepository,
    onLoginSuccess: () -> Unit
) {
    // 1. Instanciar el ViewModel con el repositorio
    val viewModel: LoginViewModel = viewModel(factory = ViewModelFactory(authRepository))
    val uiState by viewModel.uiState.collectAsState()

    // Estados de entrada del formulario
    var email by remember { mutableStateOf("test@fitlife.com") } // Valores de prueba
    var password by remember { mutableStateOf("password123") }

    // Estado de la validación del formulario (IE3.3)
    val isEmailValid = email.isNotBlank() && android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    val isPasswordValid = password.length >= 6
    val isFormValid = isEmailValid && isPasswordValid

    // Observar el estado de la UI
    val context = LocalContext.current
    LaunchedEffect(uiState) {
        when (uiState) {
            AuthUiState.Success -> {
                // Navegación a Home
                onLoginSuccess()
                viewModel.resetState() // Resetear para futuros logouts
            }
            is AuthUiState.Error -> {
                // Mostrar error (IE3.4)
                val errorMessage = (uiState as AuthUiState.Error).message
                Toast.makeText(context, errorMessage, Toast.LENGTH_LONG).show()
                viewModel.resetState()
            }
            else -> {} // Idle o Loading, handled below
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("FitLife SPA Login") }) }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // TITULO Y LOGO (IE3.1)
            Text("Bienvenido a FitLife", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(32.dp))

            // Campo Email
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                isError = !isEmailValid && email.isNotEmpty(),
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth(),
                supportingText = {
                    if (!isEmailValid && email.isNotEmpty()) {
                        Text("Ingresa un email válido.", color = MaterialTheme.colorScheme.error)
                    }
                }
            )
            Spacer(Modifier.height(16.dp))

            // Campo Contraseña
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                isError = !isPasswordValid && password.isNotEmpty(),
                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth(),
                supportingText = {
                    if (!isPasswordValid && password.isNotEmpty()) {
                        Text("Mínimo 6 caracteres.", color = MaterialTheme.colorScheme.error)
                    }
                }
            )
            Spacer(Modifier.height(32.dp))

            // Botón de Login
            Button(
                onClick = { viewModel.login(email, password) },
                enabled = isFormValid && uiState != AuthUiState.Loading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                if (uiState == AuthUiState.Loading) {
                    // Animación de Carga (IE3.4)
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 3.dp
                    )
                } else {
                    Text("INICIAR SESIÓN")
                }
            }
        }
    }
}

