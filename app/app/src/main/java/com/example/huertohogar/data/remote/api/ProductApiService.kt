package com.example.huertohogar.data.remote.api

import com.example.huertohogar.data.remote.dto.ProductDto
import com.example.huertohogar.data.remote.dto.CrearProductoRequest

import retrofit2.http.*

interface ProductApiService {

    @GET("api/productos")
    suspend fun listarTodos(): List<ProductDto>

    @GET("api/categorias")
    suspend fun listarCategorias(): List<com.example.huertohogar.data.remote.dto.CategoriaDto>

    @GET("api/productos/{id}")
    suspend fun obtenerPorId(@Path("id") id: Long): ProductDto

    @GET("api/productos/categoria/{codigo}")
    suspend fun listarPorCategoria(@Path("codigo") codigo: String): List<ProductDto>

    @GET("api/productos/ofertas")
    suspend fun listarOfertas(): List<ProductDto>

    @POST("api/productos")
    suspend fun crearProducto(@Body dto: CrearProductoRequest)

    @PUT("api/productos/{id}")
    suspend fun actualizar(
        @Path("id") id: Long,
        @Body producto: CrearProductoRequest
    ): ProductDto

    @DELETE("api/productos/{id}")
    suspend fun eliminar(@Path("id") id: Long?)

    @Multipart
    @POST("api/productos/{id}/imagen")
    suspend fun subirImagen(
        @Path("id") id: Long,
        @Part imagen: okhttp3.MultipartBody.Part
    ): ProductDto
}
