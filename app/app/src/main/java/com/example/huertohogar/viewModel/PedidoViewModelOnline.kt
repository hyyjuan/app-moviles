package com.example.huertohogar.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavHostController
import com.example.huertohogar.data.remote.dto.PedidoDto
import com.example.huertohogar.data.remote.dto.SolicitudPedidoDto
import com.example.huertohogar.data.repositorio.PedidoRepositoryOnline
import com.example.huertohogar.data.remote.dto.CrearProductoRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.huertohogar.data.local.CarritoItem
import com.example.huertohogar.data.remote.dto.ProductDto

class PedidoViewModelOnline(
    private val repo: PedidoRepositoryOnline = PedidoRepositoryOnline()
) : ViewModel() {

    private val _misPedidos = MutableStateFlow<List<PedidoDto>>(emptyList())
    val misPedidos = _misPedidos.asStateFlow()

    private val _todosLosPedidos = MutableStateFlow<List<PedidoDto>>(emptyList())
    val todosLosPedidos = _todosLosPedidos.asStateFlow()
    private val _carrito = MutableStateFlow<List<CarritoItem>>(emptyList())
    val carrito = _carrito.asStateFlow()

    // --------------------------------------------------------------------
    // CREAR PEDIDO
    // --------------------------------------------------------------------
    fun crearPedido(direccion: String, nav: NavHostController, tiendaVM: TiendaViewModelOnline) {
        viewModelScope.launch {
            val items = tiendaVM.obtenerItemsParaAPI()

            val dto = SolicitudPedidoDto(
                direccionEntrega = direccion,
                items = items.map {
                    SolicitudPedidoDto.ItemPedido(
                        productoId = it.productoId,
                        cantidad = it.cantidad
                    )
                }
            )

            try {
                val creado = repo.crearPedido(dto)
                if (creado != null) {
                    tiendaVM.limpiarCarrito()
                    nav.navigate("confirmacion") {
                        popUpTo("checkout") { inclusive = true }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                // Idealmente mostrar un mensaje de error al usuario
            }
        }
    }


    // --------------------------------------------------------------------
    // MIS PEDIDOS
    // --------------------------------------------------------------------
    // --------------------------------------------------------------------
    // MIS PEDIDOS
    // --------------------------------------------------------------------
    fun obtenerMisPedidos() {
        viewModelScope.launch {
            _misPedidos.value = repo.misPedidos()
        }
    }

    // --------------------------------------------------------------------
    // ADMIN — TODOS LOS PEDIDOS
    // --------------------------------------------------------------------
    fun obtenerTodosLosPedidos() {
        viewModelScope.launch {
            _todosLosPedidos.value = repo.todosPedidos()
        }
    }

    // Método 'crearProducto' y 'obtenerProductos' eliminados porque pertenecen a TiendaViewModel.


    fun cambiarEstado(id: Long, nav: NavHostController) {
        viewModelScope.launch {
            repo.cambiarEstado(id, "PREPARACION")
            obtenerTodosLosPedidos()
        }
    }
    fun agregarAlCarrito(producto: ProductDto) {
        val actual = _carrito.value.toMutableList()

        val existente = actual.find { it.producto.id == producto.id }

        if (existente != null) {
            existente.cantidad++
        } else {
            actual.add(CarritoItem(producto))
        }

        _carrito.value = actual
    }

    fun disminuirCantidad(item: CarritoItem) {
        if (item.cantidad > 1) {
            item.cantidad--
            _carrito.value = _carrito.value.toList()
        }
    }

    fun aumentarCantidad(item: CarritoItem) {
        item.cantidad++
        _carrito.value = _carrito.value.toList()
    }

    fun eliminarDelCarrito(item: CarritoItem) {
        _carrito.value = _carrito.value.filter { it.producto.id != item.producto.id }
    }

}
