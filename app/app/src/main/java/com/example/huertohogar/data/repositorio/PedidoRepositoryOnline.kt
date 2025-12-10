package com.example.huertohogar.data.repositorio

import com.example.huertohogar.data.remote.ApiClient
import com.example.huertohogar.data.remote.dto.PedidoDto
import com.example.huertohogar.data.remote.dto.SolicitudPedidoDto

class PedidoRepositoryOnline {

    private val api = ApiClient.pedidoApi

    suspend fun crearPedido(dto: SolicitudPedidoDto): PedidoDto =
        api.crearPedido(dto)

    suspend fun misPedidos(): List<PedidoDto> =
        api.misPedidos()

    suspend fun todosPedidos(): List<PedidoDto> =
        api.pedidosAdmin()

    suspend fun cambiarEstado(id: Long, estado: String): PedidoDto =
        api.actualizarEstado(id, estado)
}
