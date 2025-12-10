package com.example.huertohogar.data.local

import com.example.huertohogar.data.remote.dto.ProductDto

data class CarritoItem(
    val producto: ProductDto,
    var cantidad: Int = 1
)
