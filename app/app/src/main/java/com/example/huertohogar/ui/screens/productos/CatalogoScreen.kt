package com.example.huertohogar.ui.screens.productos

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.huertohogar.ui.components.ProductCard
import com.example.huertohogar.ui.theme.GreenPrimary
import com.example.huertohogar.ui.theme.BackgroundLight
import com.example.huertohogar.viewModel.TiendaViewModelOnline

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogoScreen(
    nav: NavHostController,
    vm: TiendaViewModelOnline = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val productos by vm.productos.collectAsState()
    val categorias by vm.categorias.collectAsState()
    var busqueda by remember { mutableStateOf("") }
    var categoriaSeleccionada by remember { mutableStateOf<String?>(null) }

    val loading by vm.loading.collectAsState()
    val error by vm.error.collectAsState()

    LaunchedEffect(Unit) {
        if (vm.productos.value.isEmpty()) {
            vm.obtenerProductos()
        }
        if (vm.categorias.value.isEmpty()) {
            vm.obtenerCategorias()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Huerto Hogar", style = MaterialTheme.typography.titleLarge) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = GreenPrimary,
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Navegar a carrito */ },
                containerColor = GreenPrimary,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.ShoppingCart, contentDescription = "Carrito")
            }
        },
        containerColor = BackgroundLight
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Barra de Búsqueda
            OutlinedTextField(
                value = busqueda,
                onValueChange = {
                    busqueda = it
                    vm.buscarProductos(it)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                placeholder = { Text("Buscar productos...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                shape = MaterialTheme.shapes.extraLarge,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GreenPrimary,
                    unfocusedBorderColor = Color.Gray
                )
            )

            // Filtros de Categoría
            Text(
                "Categorías",
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(bottom = 8.dp, start = 4.dp),
                color = MaterialTheme.colorScheme.secondary
            )
            
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                contentPadding = PaddingValues(horizontal = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                   CategoryCard(
                       nombre = "Todos",
                       imagen = com.example.huertohogar.R.drawable.tomates, // Default
                       isSelected = categoriaSeleccionada == null,
                       onClick = {
                           categoriaSeleccionada = null
                           vm.obtenerProductos()
                       }
                   )
                }
                items(categorias) { cat ->
                    CategoryCard(
                        nombre = cat.nombre,
                        imagen = getImageForCategory(cat.nombre),
                        isSelected = categoriaSeleccionada == cat.codigo,
                        onClick = {
                            categoriaSeleccionada = cat.codigo
                            vm.obtenerProductosPorCategoria(cat.codigo)
                        }
                    )
                }
            }

            // Contenido Principal
            Box(modifier = Modifier.fillMaxSize()) {
                if (loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = GreenPrimary
                    )
                } else if (error != null) {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Error de conexión",
                            color = MaterialTheme.colorScheme.error
                        )
                        Button(
                            onClick = { vm.obtenerProductos() },
                            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                        ) {
                            Text("Reintentar")
                        }
                    }
                } else if (productos.isEmpty()) {
                    Text(
                        "No se encontraron productos.",
                        modifier = Modifier.align(Alignment.Center),
                        style = MaterialTheme.typography.bodyLarge
                    )
                } else {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(bottom = 80.dp) // Espacio para el FAB
                    ) {
                        items(productos) { p ->
                            ProductCard(
                                product = p,
                                onClick = { nav.navigate("producto/${p.id}") },
                                onAdd = { vm.agregarAlCarrito(p) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CategoryCard(
    nombre: String,
    imagen: Int,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) GreenPrimary else Color.White
        ),
        elevation = CardDefaults.cardElevation(4.dp),
        modifier = Modifier.width(100.dp).height(120.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(8.dp).fillMaxSize(),
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = androidx.compose.ui.res.painterResource(id = imagen),
                contentDescription = null,
                modifier = Modifier.size(60.dp).padding(bottom = 8.dp),
                contentScale = androidx.compose.ui.layout.ContentScale.Fit
            )
            Text(
                text = nombre,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isSelected) Color.White else Color.Black,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                maxLines = 2
            )
        }
    }
}

fun getImageForCategory(nombre: String): Int {
    return when (nombre.lowercase()) {
        "frutas" -> com.example.huertohogar.R.drawable.manza_fuji
        "verduras" -> com.example.huertohogar.R.drawable.lechuga_hidroponica
        "lacteos" -> com.example.huertohogar.R.drawable.leche_entera
        "abarrotes" -> com.example.huertohogar.R.drawable.harina
        else -> com.example.huertohogar.R.drawable.tomates
    }
}
