package com.example.huertohogar.ui.screens.pedido

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.huertohogar.viewModel.TiendaViewModelOnline
import com.example.huertohogar.viewModel.PedidoViewModelOnline
import com.example.huertohogar.ui.theme.GreenPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PedidoScreen(
    navController: NavController,
    tiendaVM: TiendaViewModelOnline = androidx.lifecycle.viewmodel.compose.viewModel(),
    pedidoVM: PedidoViewModelOnline = androidx.lifecycle.viewmodel.compose.viewModel()
) {

    val carrito by tiendaVM.carrito.collectAsState()

    var direccion by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Confirmar Pedido") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = direccion,
                onValueChange = { direccion = it },
                label = { Text("Dirección de entrega") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Total: $${tiendaVM.totalCarrito()}",
                style = MaterialTheme.typography.headlineSmall,
                color = GreenPrimary
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {

                    pedidoVM.crearPedido(
                        direccion,                                // parámetro 1
                        navController as NavHostController,            // parámetro 2 (NavHostController)
                        tiendaVM                                       // parámetro 3 (TiendaViewModelOnline)
                    )

                    tiendaVM.limpiarCarrito()
                }
            ) {
                Text("Confirmar Pedido")
            }
        }
    }
}
