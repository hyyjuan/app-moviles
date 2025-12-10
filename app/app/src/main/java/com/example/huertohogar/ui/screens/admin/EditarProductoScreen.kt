package com.example.huertohogar.ui.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.huertohogar.ui.components.HuertoButton
import com.example.huertohogar.ui.components.HuertoInput
import com.example.huertohogar.viewModel.TiendaViewModelOnline

@Composable
fun EditarProductoScreen(
    nav: NavHostController,
    id: Long,
    vm: TiendaViewModelOnline = androidx.lifecycle.viewmodel.compose.viewModel()
) {

    val producto = vm.obtenerProducto(id)

    var nombre by remember { mutableStateOf(producto?.nombre ?: "") }
    var descripcion by remember { mutableStateOf(producto?.descripcion ?: "") }
    var precio by remember { mutableStateOf(producto?.precio?.toString() ?: "") }
    var stock by remember { mutableStateOf(producto?.stock?.toString() ?: "") }
    var stockCritico by remember { mutableStateOf(producto?.stockCritico?.toString() ?: "") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {

        Text(
            if (id == 0L) "Crear Producto" else "Editar Producto",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        HuertoInput(nombre, { nombre = it }, "Nombre")
        Spacer(Modifier.height(12.dp))

        HuertoInput(descripcion, { descripcion = it }, "Descripción")
        Spacer(Modifier.height(12.dp))

        HuertoInput(precio, { precio = it }, "Precio")
        Spacer(Modifier.height(12.dp))

        HuertoInput(stock, { stock = it }, "Stock")
        Spacer(Modifier.height(12.dp))

        HuertoInput(stockCritico, { stockCritico = it }, "Stock crítico")
        Spacer(Modifier.height(24.dp))

        HuertoButton(
            text = if (id == 0L) "Crear" else "Guardar cambios",
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                vm.guardarProducto(
                    id = id,
                    nombre = nombre,
                    descripcion = descripcion,
                    precio = precio.toDouble(),
                    stock = stock.toInt(),
                    stockCritico = stockCritico.toInt(),
                    nav = nav
                )
            }
        )

        // BOTÓN SUBIR IMAGEN (Solo si el producto ya existe, id != 0)
        if (id != 0L) {
            Spacer(Modifier.height(24.dp))
            HorizontalDivider()
            Spacer(Modifier.height(24.dp))

            Text("Imagen del Producto", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))

            val context = androidx.compose.ui.platform.LocalContext.current
            val launcher = androidx.activity.compose.rememberLauncherForActivityResult(
                contract = androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia()
            ) { uri ->
                if (uri != null) {
                    val inputStream = context.contentResolver.openInputStream(uri)
                    val file = java.io.File(context.cacheDir, "upload_image.jpg")
                    val outputStream = java.io.FileOutputStream(file)
                    inputStream?.copyTo(outputStream)
                    inputStream?.close()
                    outputStream.close()

                    vm.subirImagen(id, file)
                }
            }

            HuertoButton(
                text = "Subir Imagen (Galería)",
                onClick = {
                    launcher.launch(
                        androidx.activity.result.PickVisualMediaRequest(
                            androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia.ImageOnly
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

