package com.example.huertohogar.ui.screens.carrito

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.huertohogar.viewModel.TiendaViewModelOnline

@Composable
fun CarritoScreen(nav: NavHostController, viewModel: TiendaViewModelOnline) {
    val carrito by viewModel.carrito.collectAsState()
    val total = viewModel.totalCarrito()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Tu Carrito", style = MaterialTheme.typography.headlineMedium)
        
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(carrito) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(item.producto.nombre, style = MaterialTheme.typography.titleMedium)
                            Text("$${item.producto.precio} x ${item.cantidad}")
                        }
                        Row {
                            Button(onClick = { viewModel.disminuirCantidad(item) }) { Text("-") }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(onClick = { viewModel.aumentarCantidad(item) }) { Text("+") }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = { viewModel.eliminarDelCarrito(item) },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                            ) { Text("X") }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Total: $$total", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { nav.navigate("checkout") },
            modifier = Modifier.fillMaxWidth(),
            enabled = carrito.isNotEmpty()
        ) {
            Text("Ir a Pagar")
        }
    }
}

data class SolicitudProductoItem(
    val productoId: Long,
    val cantidad: Int
)
