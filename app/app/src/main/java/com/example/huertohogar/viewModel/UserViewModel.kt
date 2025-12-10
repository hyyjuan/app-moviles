package com.example.huertohogar.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.huertohogar.data.remote.dto.UsuarioDto
import com.example.huertohogar.data.repositorio.UserRepositoryOnline
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel(
    private val repo: UserRepositoryOnline = UserRepositoryOnline()
) : ViewModel() {

    private val _usuario = MutableStateFlow<UsuarioDto?>(null)
    val usuario = _usuario.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    fun cargarMisDatos() {
        viewModelScope.launch {
            _error.value = null
            try {
                _usuario.value = repo.obtenerMisDatos()
            } catch (e: Exception) {
                e.printStackTrace()
                _usuario.value = null
                _error.value = "Error al cargar datos: ${e.message}"
            }
        }
    }

    fun logout(onFinish: () -> Unit) {
        // Aquí debes limpiar tu token guardado en DataStore
        onFinish()
    }
}
