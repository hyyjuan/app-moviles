package com.example.huertohogar.data.remote.api

import com.example.huertohogar.data.remote.dto.LoginRequest
import com.example.huertohogar.data.remote.dto.LoginResponse
import com.example.huertohogar.data.remote.dto.RegisterRequest
import com.example.huertohogar.data.remote.dto.UsuarioDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApi {

    @POST("api/auth/login")
    suspend fun login(@Body req: LoginRequest): LoginResponse

    @POST("api/auth/register")
    suspend fun register(@Body req: RegisterRequest): LoginResponse

    @GET("api/auth/profile")
    suspend fun getProfile(): UsuarioDto
}
