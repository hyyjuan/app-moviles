package com.example.huertohogar.data.remote.dto

data class CrearProductoRequest(
    val codigo: String,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val stock: Int,
    val stockCritico: Int,
    val categoriaCodigo: String,
    val urlImagen: String,
    val enOferta: Boolean = false
)
