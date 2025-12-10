package com.example.huertohogar.ui.screens.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.huertohogar.ui.components.HuertoInput
import com.example.huertohogar.viewModel.AuthViewModelOnline
import androidx.compose.ui.platform.LocalContext
import com.example.huertohogar.viewModel.AuthViewModelOnlineFactory

@Composable
fun RegistroScreen(
    nav: NavHostController,
    vm: AuthViewModelOnline = viewModel(
        factory = AuthViewModelOnlineFactory(LocalContext.current)
    )
) {
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var repetir by remember { mutableStateOf("") }
    var localError by remember { mutableStateOf<String?>(null) }

    val regState by vm.loginState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Crear Cuenta",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        HuertoInput(
            value = nombre,
            onValueChange = { nombre = it },
            label = "Nombre"
        )
        
        Spacer(Modifier.height(12.dp))

        HuertoInput(
            value = correo,
            onValueChange = { correo = it },
            label = "Correo"
        )

        Spacer(Modifier.height(12.dp))

        HuertoInput(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = "Contraseña"
        )

        Spacer(Modifier.height(12.dp))

        HuertoInput(
            value = repetir,
            onValueChange = { repetir = it },
            label = "Repetir contraseña"
        )

        Spacer(Modifier.height(24.dp))

        if (localError != null) {
             Text(
                 text = localError!!,
                 color = MaterialTheme.colorScheme.error,
                 modifier = Modifier.padding(bottom = 12.dp)
             )
        }

        Button(
            onClick = {
                localError = null
                if (nombre.isBlank() || correo.isBlank() || contrasena.isBlank()) {
                    localError = "Todos los campos son obligatorios"
                    return@Button
                }
                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                    localError = "El correo no es válido"
                    return@Button
                }
                if (contrasena.length < 6) {
                    localError = "La contraseña debe tener al menos 6 caracteres"
                    return@Button
                }
                if (contrasena != repetir) {
                    localError = "Las contraseñas no coinciden"
                    return@Button
                }

                vm.registrar(nombre, correo, contrasena, nav)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrarme")
        }

        if (regState.loading) {
            CircularProgressIndicator()
        }

        regState.error?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }
    }
}

