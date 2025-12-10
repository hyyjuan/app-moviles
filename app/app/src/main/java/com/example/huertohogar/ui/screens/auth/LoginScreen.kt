package com.example.huertohogar.ui.screens.auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.huertohogar.ui.components.HuertoButton
import com.example.huertohogar.ui.components.HuertoInput
import com.example.huertohogar.viewModel.AuthViewModelOnlineFactory
import com.example.huertohogar.viewModel.AuthViewModelOnline

@Composable
fun LoginScreen(
    nav: NavHostController,
    vm: AuthViewModelOnline = viewModel(
        factory = AuthViewModelOnlineFactory(LocalContext.current)
    )
) {
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    val loginState by vm.loginState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Iniciar Sesión",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        HuertoInput(
            value = correo,
            onValueChange = { correo = it },
            label = "Correo electrónico",
            modifier = Modifier.padding(bottom = 12.dp)
        )

        HuertoInput(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = "Contraseña",
            modifier = Modifier.padding(bottom = 16.dp)
        )

        HuertoButton(
            text = "Ingresar",
            onClick = { vm.login(correo, contrasena, nav) },
            modifier = Modifier.fillMaxWidth()
        )

        if (loginState.error != null) {
            Text(
                text = loginState.error!!,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 12.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "¿No tienes cuenta? Registrarse",
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .clickable { nav.navigate("registro") },
            color = MaterialTheme.colorScheme.primary
        )
    }
}

