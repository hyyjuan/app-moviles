package com.example.huertohogar.ui.screens.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.huertohogar.viewModel.UserViewModel
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavController,
    vm: UserViewModel = viewModel()
) {
    val usuario by vm.usuario.collectAsState()

    // Cargar datos al entrar
    LaunchedEffect(Unit) {
        vm.cargarMisDatos()
    }
    
    val error by vm.error.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Perfil") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            
            if (error != null) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (error!!.contains("404")) "No se encontró tu perfil. ¿Quizás se borró la base de datos?" else error ?: "Error desconocido",
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(Modifier.height(8.dp))
                        Button(
                            onClick = { 
                                vm.logout { 
                                    navController.navigate("login") {
                                        popUpTo("home") { inclusive = true }
                                    }
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                        ) {
                            Text("Ir a Iniciar Sesión / Registrarse")
                        }
                    }
                }
            }

            usuario?.let {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {

                        Text("Nombre:", style = MaterialTheme.typography.labelLarge)
                        Text(text = it.nombre, style = MaterialTheme.typography.titleLarge)


                        Spacer(Modifier.height(10.dp))

                        Text("Correo:", style = MaterialTheme.typography.labelLarge)
                        Text(it.correoElectronico)

                        Spacer(Modifier.height(10.dp))

                        Text("Rol:", style = MaterialTheme.typography.labelLarge)
                        it.rol?.let { text -> Text(text, style = MaterialTheme.typography.titleLarge) }

                        Spacer(Modifier.height(10.dp))

                        Text("ID Usuario:", style = MaterialTheme.typography.labelLarge)
                        Text(it.id.toString())
                    }
                }
            }

            Spacer(Modifier.height(30.dp))

            // BOTÓN SOLO ADMIN / VENDEDOR
            if (usuario?.rol == "ADMIN" || usuario?.rol == "VENDEDOR") {
                Button(
                    onClick = { navController.navigate("adminScreen") }, // Check route name in NavGraph!
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                ) {
                    Text("Panel Administrador")
                }
                Spacer(Modifier.height(10.dp))
            }

            // Botón Sobre Nosotros
            Button(
                onClick = { navController.navigate("about") },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text("Sobre Nosotros & Tiendas")
            }

            Spacer(Modifier.height(10.dp))

            // Botón logout
            Button(
                onClick = {
                    vm.logout {
                        navController.navigate("login") {
                            popUpTo("profileScreen") { inclusive = true }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cerrar sesión")
            }
        }
    }
}
