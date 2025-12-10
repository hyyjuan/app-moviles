package com.example.huertohogar.data.repositorio

import com.example.huertohogar.data.remote.ApiClient
import com.example.huertohogar.data.remote.api.ProductApiService
import com.example.huertohogar.data.remote.dto.ProductDto
import com.example.huertohogar.data.remote.dto.CrearProductoRequest
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody

class ProductRepositoryOnline(
    private val api: ProductApiService = ApiClient.retrofit.create(ProductApiService::class.java)
) {

    suspend fun obtenerProductos(): List<ProductDto> = try {
        api.listarTodos()
    } catch (e: Exception) {
        e.printStackTrace()
        emptyList()
    }

    suspend fun obtenerProducto(id: Long): ProductDto? = try {
        api.obtenerPorId(id)
    } catch (e: Exception) {
        null
    }

    suspend fun obtenerPorCategoria(codigo: String): List<ProductDto> = try {
        api.listarPorCategoria(codigo)
    } catch (e: Exception) {
        e.printStackTrace()
        emptyList()
    }

    suspend fun crearProducto(dto: CrearProductoRequest): Boolean {
        return try {
            api.crearProducto(dto)
            true
        } catch (e: Exception) {
            false
        }
    }
    suspend fun obtenerProductosPorCategoria(codigo: String): List<ProductDto> {
        return try {
            api.listarPorCategoria(codigo)
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun obtenerCategorias(): List<com.example.huertohogar.data.remote.dto.CategoriaDto> {
        return try {
            api.listarCategorias()
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun actualizarProducto(id: Long, dto: CrearProductoRequest): Boolean = try {
        api.actualizar(id, dto)
        true
    } catch (e: Exception) {
        false
    }

    suspend fun eliminarProducto(id: Long?) {
        try { api.eliminar(id) } catch (_: Exception) {}
    }

    suspend fun subirImagen(id: Long, archivo: java.io.File) {
        // Syntax for OkHttp 4+ (referencing standard libraries)
        val requestFile = archivo.asRequestBody("image/*".toMediaTypeOrNull())
        val body = MultipartBody.Part.createFormData("archivo", archivo.name, requestFile)
        api.subirImagen(id, body)
    }
}
