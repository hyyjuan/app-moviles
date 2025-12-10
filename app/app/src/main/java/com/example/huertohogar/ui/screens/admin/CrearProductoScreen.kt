package com.example.huertohogar.ui.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.huertohogar.data.remote.dto.CrearProductoRequest
import com.example.huertohogar.viewModel.TiendaViewModelOnline
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrearProductoScreen(
    navController: NavController,
    tiendaVM: TiendaViewModelOnline
) {
    var nombre by remember { mutableStateOf("") }
    var codigo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var imagenUrl by remember { mutableStateOf("") }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Crear Producto") }) }
    ) { padding ->

        Column(
            Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
            OutlinedTextField(value = codigo, onValueChange = { codigo = it }, label = { Text("Código") })
            OutlinedTextField(value = descripcion, onValueChange = { descripcion = it }, label = { Text("Descripción") })
            OutlinedTextField(value = precio, onValueChange = { precio = it }, label = { Text("Precio") })
            OutlinedTextField(value = stock, onValueChange = { stock = it }, label = { Text("Stock") })
            OutlinedTextField(value = categoria, onValueChange = { categoria = it }, label = { Text("Categoría código") })
            OutlinedTextField(value = imagenUrl, onValueChange = { imagenUrl = it }, label = { Text("URL Imagen") })

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    val dto = CrearProductoRequest(
                        codigo = codigo,
                        nombre = nombre,
                        descripcion = descripcion,
                        precio = precio.toDouble(),
                        stock = stock.toInt(),
                        stockCritico = 1,
                        categoriaCodigo = categoria,
                        urlImagen = imagenUrl
                    )
                    tiendaVM.crearProducto(dto)
                    navController.popBackStack()
                }
            ) { Text("Guardar") }
        }
    }
}
