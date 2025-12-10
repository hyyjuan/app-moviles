package com.example.huertohogar.data.remote.dto
data class ProductDto(
    val id: Long?,
    val codigo: String,
    val nombre: String,
    val descripcion: String?,
    val precio: Double,
    val stock: Int,
    val stockCritico: Int?,
    val categoria: CategoriaDto?,
    val urlImagen: String?,
    val enOferta: Boolean?
)
