package com.example.huertohogar.data.remote.api

import com.example.huertohogar.data.remote.ApiClient
import com.example.huertohogar.data.remote.dto.UsuarioDto
import retrofit2.http.GET

interface UserApiService {

    @GET("api/usuarios/mis-datos")
    suspend fun obtenerMisDatos(): UsuarioDto

    companion object {
        val instance: UserApiService by lazy {
            ApiClient.retrofit.create(UserApiService::class.java)
        }
    }
}
