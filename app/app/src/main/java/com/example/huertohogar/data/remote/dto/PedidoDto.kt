package com.example.huertohogar.data.remote.dto
data class PedidoDto(
    val id: Long,
    val fecha: String,
    val estado: String,
    val total: Double,
    val items: List<DetallePedidoDto>,
    val cliente: UsuarioDto
)


