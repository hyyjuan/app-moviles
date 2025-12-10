package com.example.huertohogar.ui.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.huertohogar.viewModel.TiendaViewModelOnline
import com.example.huertohogar.ui.components.HuertoButton
import androidx.compose.foundation.lazy.items
@Composable
fun AdminProductosScreen(
    nav: NavHostController,
    vm: TiendaViewModelOnline = androidx.lifecycle.viewmodel.compose.viewModel()
) {

    val productos by vm.productos.collectAsState()

    LaunchedEffect(Unit) {
        vm.obtenerProductos()
    }

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            "Administrar Productos",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        HuertoButton(
            text = "Crear nuevo producto",
            onClick = { nav.navigate("adminProductoEdit/0") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(productos) { p ->

                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {

                    Column(modifier = Modifier.padding(16.dp)) {

                        Text(p.nombre, style = MaterialTheme.typography.titleLarge)
                        Text("Código: ${p.codigo}")
                        Text("Precio: $${p.precio}")

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            OutlinedButton(onClick = {
                                nav.navigate("adminProductoEdit/${p.id}")
                            }) {
                                Text("Editar")
                            }

                            OutlinedButton(
                                onClick = { vm.eliminarProducto(p.id) },
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = MaterialTheme.colorScheme.error
                                )
                            ) {
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}
