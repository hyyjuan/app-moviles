package com.example.huertohogar.data.remote.dto

import com.google.gson.annotations.SerializedName

data class UsuarioDto(
    val id: Long?,
    @SerializedName("nombres")
    val nombre: String,
    val apellidos: String?,
    val correoElectronico: String,
    val rol: String?
)
