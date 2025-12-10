package com.example.huertohogar.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class ItemNavegacion(val ruta: String, val titulo: String, val icono: ImageVector) {
    object Inicio : ItemNavegacion("home", "Inicio", Icons.Default.Home)
    object Catalogo : ItemNavegacion("catalogo", "Catálogo", Icons.Default.List)
    object Carrito : ItemNavegacion("carrito", "Carrito", Icons.Default.ShoppingCart)
    object Perfil : ItemNavegacion("perfil", "Perfil", Icons.Default.Person)
}

@Composable
fun BarraNavegacion(controladorNav: NavHostController) {
    val items = listOf(
        ItemNavegacion.Inicio,
        ItemNavegacion.Catalogo,
        ItemNavegacion.Carrito,
        ItemNavegacion.Perfil
    )

    NavigationBar {
        val entradaPilaNav by controladorNav.currentBackStackEntryAsState()
        val rutaActual = entradaPilaNav?.destination?.route

        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icono, contentDescription = item.titulo) },
                label = { Text(item.titulo) },
                selected = rutaActual == item.ruta,
                onClick = {
                    controladorNav.navigate(item.ruta) {
                        // Pop up to the start destination of the graph to
                        // avoid building up a large stack of destinations
                        // on the back stack as users select items
                        popUpTo(controladorNav.graph.findStartDestination().id) {
                            saveState = true
                        }
                        // Avoid multiple copies of the same destination when
                        // reselecting the same item
                        launchSingleTop = true
                        // Restore state when reselecting a previously selected item
                        restoreState = true
                    }
                }
            )
        }
    }
}
