package com.example.huertohogar.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import com.example.huertohogar.ui.screens.auth.SplashScreen
import com.example.huertohogar.ui.screens.auth.LoginScreen
import com.example.huertohogar.ui.screens.auth.RegistroScreen

import com.example.huertohogar.ui.screens.home.HomeScreen
import com.example.huertohogar.ui.screens.home.AboutScreen
import com.example.huertohogar.ui.screens.productos.CatalogoScreen
import com.example.huertohogar.ui.screens.productos.ProductoDetalleScreen

import com.example.huertohogar.ui.screens.carrito.CarritoScreen
import com.example.huertohogar.ui.screens.checkout.CheckoutScreen
import com.example.huertohogar.ui.screens.checkout.ConfirmacionScreen

import com.example.huertohogar.ui.screens.pedido.MisPedidosScreen

import com.example.huertohogar.ui.screens.admin.AdminProductosScreen
import com.example.huertohogar.ui.screens.admin.EditarProductoScreen
import com.example.huertohogar.ui.screens.admin.AdminPedidosScreen
import com.example.huertohogar.ui.screens.auth.ProfileScreen

import com.example.huertohogar.viewModel.AuthViewModelOnline
import com.example.huertohogar.viewModel.PedidoViewModelOnline
import com.example.huertohogar.viewModel.TiendaViewModelOnline

@Composable
fun AppNavGraph(nav: NavHostController) {

    // ViewModels globales de la app
    val context = androidx.compose.ui.platform.LocalContext.current
    val authFactory = com.example.huertohogar.viewModel.AuthViewModelOnlineFactory(context)

    val authVM: AuthViewModelOnline = viewModel(factory = authFactory)
    val tiendaVM: TiendaViewModelOnline = viewModel()
    val pedidoVM: PedidoViewModelOnline = viewModel()

    NavHost(
        navController = nav,
        startDestination = "splash"
    ) {

        // ------------------------------------------------------------
        // AUTH
        // ------------------------------------------------------------
        composable("splash") { SplashScreen(nav) }
        composable("login") { LoginScreen(nav, authVM) }
        composable("registro") { RegistroScreen(nav, authVM) }

        // ------------------------------------------------------------
        // HOME
        // ------------------------------------------------------------
        composable("home") { HomeScreen(nav) }

        // ------------------------------------------------------------
        // PRODUCTOS
        // ------------------------------------------------------------
        composable("catalogo") {
            tiendaVM.obtenerProductos()
            CatalogoScreen(nav, tiendaVM)
        }

        composable("producto/{id}") {
            val id = it.arguments?.getString("id")!!.toLong()
            ProductoDetalleScreen(nav, id, tiendaVM)
        }
        composable("perfil") { ProfileScreen(nav) }

        // ------------------------------------------------------------
        // CARRITO
        // ------------------------------------------------------------
        composable("carrito") { CarritoScreen(nav, tiendaVM) }

        composable("checkout") { CheckoutScreen(nav, tiendaVM, pedidoVM) }

        composable("confirmacion") { ConfirmacionScreen(nav) }

        // ------------------------------------------------------------
        // CLIENTE — PEDIDOS
        // ------------------------------------------------------------
        composable("misPedidos") { MisPedidosScreen(nav, pedidoVM) }

        // ------------------------------------------------------------
        // ADMIN — PRODUCTOS
        // ------------------------------------------------------------
        composable("adminProductos") { AdminProductosScreen(nav, tiendaVM) }

        composable("adminProductoEdit/{id}") {
            val id = it.arguments?.getString("id")!!.toLong()
            EditarProductoScreen(nav, id, tiendaVM)
        }

        // ------------------------------------------------------------
        // ADMIN — PEDIDOS
        // ------------------------------------------------------------
        composable("adminPedidos") { AdminPedidosScreen(nav, pedidoVM) }

        composable("about") {
            AboutScreen(nav)
        }
    }
}
