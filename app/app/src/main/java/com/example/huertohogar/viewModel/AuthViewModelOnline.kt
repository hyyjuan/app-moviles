package com.example.huertohogar.viewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavHostController
import com.example.huertohogar.data.remote.ApiClient
import com.example.huertohogar.data.remote.dto.LoginRequest
import com.example.huertohogar.data.remote.dto.RegisterRequest
import com.example.huertohogar.data.repository.AuthRepositoryOnline
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// -----------------------------------------------------------
// ESTADO DEL LOGIN / REGISTRO
// -----------------------------------------------------------
data class LoginState(
    val loading: Boolean = false,
    val error: String? = null
)

class AuthViewModelOnline(
    private val repo: AuthRepositoryOnline,
    private val context: Context
) : ViewModel() {

    private val _loginState = MutableStateFlow(LoginState())
    val loginState = _loginState.asStateFlow()

    private val _usuario = MutableStateFlow<String?>(null)
    val usuario = _usuario.asStateFlow()

    // -----------------------------------------------------------
    // LOGIN
    // -----------------------------------------------------------
    fun login(correo: String, password: String, nav: NavHostController) {
        if (!validateLogin(correo, password)) return

        viewModelScope.launch {

            _loginState.value = LoginState(loading = true)

            val request = LoginRequest(
                correoElectronico = correo,
                contrasena = password
            )


            // Llamamos al repositorio
            val result = repo.login(request)

            result.onSuccess { response ->
                ApiClient.tokenProvider = { response.token }

                // Obtener perfil del usuario
                val perfil = repo.getProfile()
                if (perfil != null) {
                    _usuario.value = perfil.nombre
                } else {
                   _usuario.value = "Usuario"
                }

                // Navegar a home
                nav.navigate("home") {
                    popUpTo("login") { inclusive = true }
                }

                _loginState.value = LoginState()
            }.onFailure { e ->
                val errorMsg = e.message ?: "Credenciales incorrectas o error de conexión"
                _loginState.value = LoginState(error = errorMsg)
            }
        }
    }

    private fun validateLogin(correo: String, password: String): Boolean {
        if (correo.isBlank() || password.isBlank()) {
            _loginState.value = LoginState(error = "Todos los campos son obligatorios")
            return false
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            _loginState.value = LoginState(error = "Formato de correo inválido")
            return false
        }
        return true
    }

    // -----------------------------------------------------------
    // REGISTRO
    // -----------------------------------------------------------
    fun registrar(nombre: String, correo: String, password: String, nav: NavHostController) {
        if (!validateRegister(nombre, correo, password)) return

        viewModelScope.launch {

            _loginState.value = LoginState(loading = true)

            val request = RegisterRequest(
                nombre = nombre,
                correoElectronico = correo,
                contrasena = password
            )

            // Llamamos al repositorio correcto
            val result = repo.register(request)

            result.onSuccess { response ->
                ApiClient.tokenProvider = { response.token }

                val perfil = repo.getProfile()
                if (perfil != null) {
                    _usuario.value = perfil.nombre
                } else {
                    _usuario.value = nombre 
                }

                nav.navigate("home") {
                    popUpTo("login") { inclusive = true }
                }

                _loginState.value = LoginState()
            }.onFailure { e ->
                // Tratar de obtener mensaje http si es posible, o usar genérico
                val errorMsg = if (e is retrofit2.HttpException) {
                     when(e.code()) {
                         400 -> "Datos incorrectos o correo ya registrado"
                         401 -> "No autorizado"
                         500 -> "Error del servidor"
                         else -> "Error desconocido (${e.code()}): ${e.message()}"
                     }
                } else {
                     e.localizedMessage ?: "No se pudo registrar (Error: ${e.javaClass.simpleName})"
                }
                _loginState.value = LoginState(error = errorMsg)
            }
        }
    }

    private fun validateRegister(nombre: String, correo: String, password: String): Boolean {
        if (nombre.isBlank() || correo.isBlank() || password.isBlank()) {
            _loginState.value = LoginState(error = "Todos los campos son obligatorios")
            return false
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            _loginState.value = LoginState(error = "Formato de correo inválido")
            return false
        }
        if (password.length < 6) {
            _loginState.value = LoginState(error = "La contraseña debe tener al menos 6 caracteres")
            return false
        }
        return true
    }

}
