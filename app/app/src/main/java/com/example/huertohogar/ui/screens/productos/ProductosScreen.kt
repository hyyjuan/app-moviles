package com.example.huertohogar.ui.screens.productos

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.huertohogar.ui.components.ProductCard
import com.example.huertohogar.viewModel.TiendaViewModelOnline

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductosScreen(
    nav: NavHostController,
    tiendaVM: TiendaViewModelOnline = androidx.lifecycle.viewmodel.compose.viewModel(),
    categoriaCodigo: String
) {

    val productos by tiendaVM.productos.collectAsState()

    // Cargar productos por categoría al entrar
    LaunchedEffect(categoriaCodigo) {
        tiendaVM.obtenerProductosPorCategoria(categoriaCodigo)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Productos categoría: $categoriaCodigo") }
            )
        }
    ) { padding ->

        if (productos.isEmpty()) {
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            items(productos) { producto ->
                ProductCard(
                    product = producto,
                    onClick = { nav.navigate("producto/${producto.id}") },
                    onAdd = { tiendaVM.agregarAlCarrito(producto) }
                )
            }
        }
    }
}
