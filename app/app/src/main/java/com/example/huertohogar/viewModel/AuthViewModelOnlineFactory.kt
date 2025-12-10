package com.example.huertohogar.viewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

import com.example.huertohogar.data.repository.AuthRepositoryOnline

class AuthViewModelOnlineFactory(
    private val context: Context
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val repo = AuthRepositoryOnline()
        return AuthViewModelOnline(repo, context) as T
    }
}

