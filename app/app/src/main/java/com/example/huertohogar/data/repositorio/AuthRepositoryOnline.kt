package com.example.huertohogar.data.repository

import com.example.huertohogar.data.remote.ApiClient
import com.example.huertohogar.data.remote.api.AuthApiService
import com.example.huertohogar.data.remote.dto.LoginRequest
import com.example.huertohogar.data.remote.dto.LoginResponse
import com.example.huertohogar.data.remote.dto.RegisterRequest
import com.example.huertohogar.data.remote.dto.UsuarioDto

class AuthRepositoryOnline(
    private val api: AuthApiService = ApiClient.authApi
) {

    // LOGIN
    // LOGIN
    suspend fun login(request: LoginRequest): Result<LoginResponse> = try {
        val response = api.login(request)
        Result.success(response)
    } catch (e: Exception) {
        e.printStackTrace()
        Result.failure(e)
    }

    // REGISTRO
    // REGISTRO
    suspend fun register(request: RegisterRequest): Result<LoginResponse> = try {
        val response = api.register(request)
        Result.success(response)
    } catch (e: Exception) {
        e.printStackTrace()
        Result.failure(e)
    }

    // PERFIL
    // PERFIL
    suspend fun getProfile(): UsuarioDto? = try {
        api.getProfile()
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}
