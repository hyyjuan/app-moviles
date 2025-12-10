package com.example.huertohogar.ui.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.huertohogar.ui.components.HuertoButton
import com.example.huertohogar.viewModel.PedidoViewModelOnline

@Composable
fun AdminPedidosScreen(
    nav: NavHostController,
    vm: PedidoViewModelOnline = androidx.lifecycle.viewmodel.compose.viewModel()
) {

    val pedidos by vm.todosLosPedidos.collectAsState()

    LaunchedEffect(Unit) {
        vm.obtenerTodosLosPedidos()
    }

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            "Administrar Pedidos",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn {
            items(pedidos) { pedido ->
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {

                    Column(modifier = Modifier.padding(16.dp)) {

                        Text("Pedido #${pedido.id}")
                        Text("Cliente: ${pedido.cliente?.correoElectronico ?: "Sin datos"}")
                        Text("Estado: ${pedido.estado}")
                        Text("Total: $${pedido.total ?: 0.0}")

                        Spacer(modifier = Modifier.height(10.dp))

                        HuertoButton(
                            text = "Cambiar estado",
                            onClick = { vm.cambiarEstado(pedido.id!!, nav) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}
