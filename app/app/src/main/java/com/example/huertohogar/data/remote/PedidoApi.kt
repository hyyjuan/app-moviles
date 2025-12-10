package com.example.huertohogar.data.remote

import com.example.huertohogar.data.remote.dto.PedidoDto
import com.example.huertohogar.data.remote.dto.SolicitudPedidoDto
import retrofit2.http.*

interface PedidoApi {

    // Crear pedido (CLIENTE)
    @POST("api/pedidos")
    suspend fun crearPedido(@Body pedido: SolicitudPedidoDto): PedidoDto

    // Pedidos del usuario autenticado (CLIENTE)
    @GET("api/pedidos/mios")
    suspend fun pedidosUsuario(): List<PedidoDto>

    // Todos los pedidos (ADMIN o VENDEDOR)
    @GET("api/pedidos")
    suspend fun pedidosAdmin(): List<PedidoDto>

    // Actualizar estado pedido (ADMIN o VENDEDOR)
    @PUT("api/pedidos/{id}/estado")
    suspend fun actualizarEstado(
        @Path("id") id: Long,
        @Query("estado") estado: String
    ): PedidoDto
}
