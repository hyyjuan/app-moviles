package com.example.huertohogar.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.huertohogar.data.repositorio.ProductRepositoryOnline

class TiendaViewModelOnlineFactory(
    private val productRepo: ProductRepositoryOnline
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TiendaViewModelOnline::class.java)) {
            return TiendaViewModelOnline(productRepo) as T
        }
        throw IllegalArgumentException("ViewModel no válido")
    }
}
