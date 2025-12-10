package com.example.huertohogar.data.remote.dto

import com.example.huertohogar.viewModel.SolicitudProductoItem

data class SolicitudPedidoDto(
    val direccionEntrega: String,
    val items: List<ItemPedido>
) {
    data class ItemPedido(
        val productoId: Long,
        val cantidad: Int
    )
}
