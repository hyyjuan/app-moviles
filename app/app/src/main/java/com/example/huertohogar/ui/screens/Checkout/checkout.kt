package com.example.huertohogar.ui.screens.checkout

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.huertohogar.ui.components.HuertoButton
import com.example.huertohogar.ui.components.HuertoInput
import com.example.huertohogar.viewModel.PedidoViewModelOnline
import com.example.huertohogar.viewModel.TiendaViewModelOnline

@Composable
fun CheckoutScreen(
    nav: NavHostController,
    tiendaVM: TiendaViewModelOnline = androidx.lifecycle.viewmodel.compose.viewModel(),
    pedidoVM: PedidoViewModelOnline = androidx.lifecycle.viewmodel.compose.viewModel()
) {

    var direccion by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        HuertoInput(
            value = direccion,
            onValueChange = { direccion = it },
            label = "Dirección de entrega",
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Total: $${tiendaVM.totalCarrito()}",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        HuertoButton(
            text = "Realizar Pedido",
            modifier = Modifier.fillMaxWidth(),
            onClick = {

                pedidoVM.crearPedido(
                    direccion,
                    nav,
                    tiendaVM
                )
            }
        )
    }
}

