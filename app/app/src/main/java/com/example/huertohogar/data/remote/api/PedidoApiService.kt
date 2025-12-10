package com.example.huertohogar.data.remote.api

import com.example.huertohogar.data.remote.dto.PedidoDto
import com.example.huertohogar.data.remote.dto.SolicitudPedidoDto
import retrofit2.http.*

interface PedidoApiService {

    @POST("/api/pedidos")
    suspend fun crearPedido(@Body dto: SolicitudPedidoDto): PedidoDto

    @GET("/api/pedidos/mios")
    suspend fun misPedidos(): List<PedidoDto>

    @GET("/api/pedidos")
    suspend fun pedidosAdmin(): List<PedidoDto>

    @PUT("/api/pedidos/{id}/estado")
    suspend fun actualizarEstado(
        @Path("id") id: Long,
        @Query("estado") estado: String
    ): PedidoDto
}
