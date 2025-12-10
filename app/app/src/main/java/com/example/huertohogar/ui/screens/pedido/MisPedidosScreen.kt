package com.example.huertohogar.ui.screens.pedido

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.huertohogar.viewModel.PedidoViewModelOnline

@Composable
fun MisPedidosScreen(
    nav: NavHostController,
    vm: PedidoViewModelOnline = androidx.lifecycle.viewmodel.compose.viewModel()
) {

    val pedidos by vm.misPedidos.collectAsState()

    LaunchedEffect(Unit) {
        vm.obtenerMisPedidos()
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                "Mis pedidos",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn {
                items(pedidos) { pedido ->

                    ElevatedCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        elevation = CardDefaults.elevatedCardElevation(6.dp)
                    ) {

                        Column(Modifier.padding(16.dp)) {

                            Text("Pedido #${pedido.id}", style = MaterialTheme.typography.titleLarge)

                            Spacer(Modifier.height(6.dp))

                            Text("Fecha: ${pedido.fecha}")
                            Text("Estado: ${pedido.estado}")
                            Text("Total: $${pedido.total}")

                            Spacer(Modifier.height(12.dp))

                            // Items resumidos
                            pedido.items.forEach { item ->
                                Text("- ${item.productoNombre} x${item.cantidad}")
                            }
                        }
                    }
                }
            }
        }
    }
}
