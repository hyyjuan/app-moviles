package com.example.huertohogar.ui.screens.productos

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.huertohogar.viewModel.TiendaViewModelOnline

@Composable
fun ProductoDetalleScreen(
    nav: NavHostController,
    id: Long,
    vm: TiendaViewModelOnline = androidx.lifecycle.viewmodel.compose.viewModel()
) {

    val producto = vm.obtenerProducto(id)

    if (producto == null) {
        Text("Producto no encontrado")
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // IMAGEN DEL PRODUCTO
        AsyncImage(
            model = producto.urlImagen,
            contentDescription = producto.nombre,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        // NOMBRE
        Text(
            text = producto.nombre,
            style = MaterialTheme.typography.headlineMedium
        )

        // PRECIO
        Text(
            text = "$${producto.precio}",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        // DESCRIPCIÓN
        Text(
            text = producto.descripcion ?: "",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        // BOTÓN AGREGAR AL CARRITO
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                vm.agregarAlCarrito(producto)
                nav.navigate("carrito")
            }
        ) {
            Text("Agregar al carrito")
        }
    }
}
