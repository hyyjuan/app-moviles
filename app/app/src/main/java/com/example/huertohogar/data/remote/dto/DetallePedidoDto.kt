package com.example.huertohogar.data.remote.dto

data class DetallePedidoDto(
    val productoId: Long,
    val productoNombre: String,
    val cantidad: Int,
    val precioUnitario: Double
)