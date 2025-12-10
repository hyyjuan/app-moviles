package com.example.huertohogar.data.repositorio

import com.example.huertohogar.data.remote.api.UserApiService

class UserRepositoryOnline(
    private val api: UserApiService = UserApiService.instance
) {

    suspend fun obtenerMisDatos() = api.obtenerMisDatos()
}
