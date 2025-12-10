package com.example.huertohogar.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavHostController
import com.example.huertohogar.data.remote.dto.ProductDto
import com.example.huertohogar.data.repositorio.ProductRepositoryOnline
import com.example.huertohogar.data.remote.dto.CrearProductoRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

import com.example.huertohogar.data.local.CarritoItem

class TiendaViewModelOnline(
    private val repo: ProductRepositoryOnline = ProductRepositoryOnline()
) : ViewModel() {



    private val _productos = MutableStateFlow<List<ProductDto>>(emptyList())
    val productos = _productos.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    // ------------------------------
    // CARRITO UNIFICADO (LISTA)
    // ------------------------------
    private val _carrito = MutableStateFlow<List<CarritoItem>>(emptyList())
    val carrito = _carrito.asStateFlow()

    // ------------------------------
    // PRODUCTOS
    // ------------------------------

    fun obtenerProductos() {
        lanzarCarga {
            val resultado = repo.obtenerProductos()
            if (resultado.isNullOrEmpty()) {
                throw Exception("No se encontraron productos o error de conexión")
            }
            _productos.value = resultado
        }
    }

    // ------------------------------
    // LISTA DE CATEGORÍAS
    // ------------------------------
    private val _categorias = MutableStateFlow<List<com.example.huertohogar.data.remote.dto.CategoriaDto>>(emptyList())
    val categorias = _categorias.asStateFlow()

    fun obtenerCategorias() {
        viewModelScope.launch {
            // Categorias pueden fallar silenciosamente sin bloquear la app, pero logeamos
            try {
                _categorias.value = repo.obtenerCategorias()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun obtenerProductosPorCategoria(codigo: String) {
        lanzarCarga {
            val resultado = repo.obtenerProductosPorCategoria(codigo)
            if (resultado.isEmpty()) {
                throw Exception("No hay productos en esta categoría")
            }
            _productos.value = resultado
        }
    }

    fun obtenerProducto(id: Long): ProductDto? {
        return _productos.value.firstOrNull { it.id == id }
    }

    fun buscarProductos(query: String) {
        viewModelScope.launch {
            _loading.value = true
            try {
                // Si la búsqueda es vacía, recargar todo
                if (query.isBlank()) {
                    val todos = repo.obtenerProductos()
                    if (todos != null) {
                        _productos.value = todos
                    }
                } else {
                    // Filtrar LOCALMENTE si ya tenemos productos, o pedir al repo si fuera búsqueda en servidor
                    // Por ahora filtramos lo que ya haya o pedimos todo y filtramos
                    val todos = repo.obtenerProductos() ?: emptyList()
                    _productos.value = todos.filter {
                        it.nombre.contains(query, ignoreCase = true)
                    }
                }
            } catch (e: Exception) {
                _error.value = "Error al buscar: ${e.message}"
            } finally {
                _loading.value = false
            }
        }
    }

    // Helper para manejar carga y errores
    private fun lanzarCarga(block: suspend () -> Unit) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            try {
                block()
            } catch (e: Exception) {
                _error.value = e.message ?: "Error desconocido"
                _productos.value = emptyList() // Limpiar lista en error
            } finally {
                _loading.value = false
            }
        }
    }

    // ------------------------------
    // CARRITO
    // ------------------------------

    fun agregarAlCarrito(producto: ProductDto) {
        val lista = _carrito.value.toMutableList()
        val encontrado = lista.find { it.producto.id == producto.id }

        if (encontrado != null) {
            encontrado.cantidad++
        } else {
            lista.add(CarritoItem(producto, 1))
        }

        _carrito.value = lista
    }

    fun aumentarCantidad(item: CarritoItem) {
        item.cantidad++
        _carrito.value = _carrito.value.toList()
    }

    fun disminuirCantidad(item: CarritoItem) {
        if (item.cantidad > 1) {
            item.cantidad--
            _carrito.value = _carrito.value.toList()
        }
    }

    fun eliminarDelCarrito(item: CarritoItem) {
        _carrito.value = _carrito.value.filter { it.producto.id != item.producto.id }
    }

    fun limpiarCarrito() {
        _carrito.value = emptyList()
    }

    fun totalCarrito(): Double {
        return _carrito.value.sumOf { it.producto.precio * it.cantidad }
    }

    // ------------------------------
    // PARA API (Checkout)
    // ------------------------------

    fun obtenerItemsParaAPI(): List<SolicitudProductoItem> {
        return _carrito.value.map {
            SolicitudProductoItem(
                productoId = it.producto.id!!,
                cantidad = it.cantidad
            )
        }
    }

    // ------------------------------
    // GUARDAR/EDITAR PRODUCTO
    // ------------------------------

    fun crearProducto(dto: CrearProductoRequest) {
        viewModelScope.launch {
            repo.crearProducto(dto)
            obtenerProductos()
        }
    }

    fun eliminarProducto(id: Long?) {
        viewModelScope.launch {
            repo.eliminarProducto(id)
            obtenerProductos()
        }
    }
    fun guardarProducto(
        id: Long,
        nombre: String,
        descripcion: String,
        precio: Double,
        stock: Int,
        stockCritico: Int,
        nav: NavHostController
    ) {
        viewModelScope.launch {

            if (id == 0L) {
                // Crear nuevo producto
                val nuevo = CrearProductoRequest(
                    codigo = "P-${System.currentTimeMillis()}",
                    nombre = nombre,
                    descripcion = descripcion,
                    precio = precio,
                    stock = stock,
                    stockCritico = stockCritico,
                    categoriaCodigo = "GEN",
                    urlImagen = ""
                )

                repo.crearProducto(nuevo)

            } else {
                // Actualizar un producto existente
                val existente = obtenerProducto(id) ?: return@launch

                val actualizado = CrearProductoRequest(
                    codigo = existente.codigo,
                    nombre = nombre,
                    descripcion = descripcion,
                    precio = precio,
                    stock = stock,
                    stockCritico = stockCritico,
                    categoriaCodigo = existente.categoria?.codigo ?: "GEN",
                    urlImagen = existente.urlImagen ?: ""
                )

                repo.actualizarProducto(id, actualizado)
            }

            obtenerProductos()   // refrescar lista
            nav.popBackStack()   // volver atrás
        }
    }

    fun subirImagen(id: Long, archivo: java.io.File) {
        viewModelScope.launch {
            try {
                repo.subirImagen(id, archivo)
                obtenerProductos()
            } catch (e: Exception) {
                _error.value = "Error al subir imagen: ${e.message}"
            }
        }
    }



}

data class SolicitudProductoItem(
    val productoId: Long,
    val cantidad: Int
)
