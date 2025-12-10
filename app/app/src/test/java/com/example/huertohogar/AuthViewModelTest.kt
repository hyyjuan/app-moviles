package com.example.huertohogar

import android.app.Application
import com.example.huertohogar.data.model.AppointmentDao
import com.example.huertohogar.viewModel.AuthViewModel
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AuthViewModelTest {

    private lateinit var viewModel: AuthViewModel
    private val mockUsuarioDao = mockk<UsuarioDao>(relaxed = true)
    private val mockAppointmentDao = mockk<AppointmentDao>(relaxed = true)
    private val mockApplication = mockk<Application>(relaxed = true)

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)

        viewModel = AuthViewModel(mockApplication, mockUsuarioDao, mockAppointmentDao)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    // --- PRUEBA 1: Validar que el nombre no esté vacío ---
    @Test
    fun `registrarUsuario falla si nombre esta vacio`() = runTest {
        viewModel.onNombreChange("") // Nombre vacío
        viewModel.onCorreoChange("test@mail.com")
        viewModel.onPasswordChange("12345678")
        viewModel.onPasswordConfirmChange("12345678")
        viewModel.onAceptoTerminosChange(true)

        var resultado = false
        viewModel.registrarUsuario { exito, msg ->
            resultado = exito
        }

        testDispatcher.scheduler.advanceUntilIdle()

        assertFalse("El registro debió fallar", resultado)
        assertEquals("Nombre requerido", viewModel.uiState.value.nombreError)
    }

    // --- PRUEBA 2: Validar formato de correo ---
    @Test
    fun `registrarUsuario falla si correo es invalido`() = runTest {
        viewModel.onNombreChange("Juan")
        viewModel.onCorreoChange("correo-malo") // Sin @ ni .com
        viewModel.onAceptoTerminosChange(true)

        viewModel.registrarUsuario { exito, _ ->
            assertFalse(exito)
        }
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("Correo inválido", viewModel.uiState.value.correoError)
    }

    // --- PRUEBA 3: Validar contraseñas no coinciden ---
    @Test
    fun `registrarUsuario falla si contrasenas no coinciden`() = runTest {
        viewModel.onNombreChange("Juan")
        viewModel.onCorreoChange("juan@mail.com")
        viewModel.onPasswordChange("12345678")
        viewModel.onPasswordConfirmChange("87654321") // Distinta
        viewModel.onAceptoTerminosChange(true)

        viewModel.registrarUsuario { exito, _ ->
            assertFalse(exito)
        }
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("Las contraseñas no coinciden", viewModel.uiState.value.passwordError)
    }

    // --- PRUEBA 4: Registro Exitoso ---
    @Test
    fun `registrarUsuario exitoso cuando todo es valido`() = runTest {
        // Configuración de datos válidos
        viewModel.onNombreChange("Juan Pérez")
        viewModel.onCorreoChange("juan@test.com")
        viewModel.onRutChange("12345678-9")
        viewModel.onTelefonoChange("987654321")
        viewModel.onPasswordChange("password123")
        viewModel.onPasswordConfirmChange("password123")
        viewModel.onAceptoTerminosChange(true)

        coEvery { mockUsuarioDao.obtenerUsuario("juan@test.com") } returns null

        var mensajeRecibido = ""
        var exitoRecibido = false

        viewModel.registrarUsuario { exito, msg ->
            exitoRecibido = exito
            mensajeRecibido = msg
        }

        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue("El registro debió ser exitoso", exitoRecibido)
        assertEquals("Registro exitoso", mensajeRecibido)

        coVerify { mockUsuarioDao.insertarUsuario(any()) }
    }
    // --- PRUEBA 5: Login Exitoso de Paciente ---
    @Test
    fun `intentarLogin exitoso para paciente`() = runTest {
        val usuarioPrueba = Usuario(
            correo = "paciente@test.com",
            nombre = "Paciente Test",
            rut = "11111111-1",
            telefono = "99999999",
            password = "password123",
            rol = "paciente"
        )
        coEvery { mockUsuarioDao.obtenerUsuario("paciente@test.com") } returns usuarioPrueba

        var loginExitoso = false
        var rolDetectado = ""

        viewModel.intentarLogin("paciente@test.com", "password123") { success, _, role ->
            loginExitoso = success
            rolDetectado = role
        }

        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue("El login debió ser exitoso", loginExitoso)
        assertEquals("paciente", rolDetectado)
        assertEquals(usuarioPrueba, viewModel.uiState.value.usuarioRegistrado)
    }

    // --- PRUEBA 6: Login Exitoso de Admin ---
    @Test
    fun `intentarLogin detecta rol admin correctamente`() = runTest {
        // Given
        val adminUser = Usuario(
            correo = "admin@huertohogar.com",
            nombre = "Admin",
            rut = "00-0",
            telefono = "00",
            password = "admin123",
            rol = "admin"
        )
        coEvery { mockUsuarioDao.obtenerUsuario("admin@huertohogar.com") } returns adminUser

        var rolDetectado = ""
        viewModel.intentarLogin("admin@huertohogar.com", "admin123") { success, _, role ->
            if (success) rolDetectado = role
        }

        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("admin", rolDetectado)
        coVerify { mockUsuarioDao.obtenerTodosLosPacientes() }
    }

    // --- PRUEBA 7: Login Fallido (Contraseña Incorrecta) ---
    @Test
    fun `intentarLogin falla con password incorrecta`() = runTest {
        val usuarioPrueba = Usuario("test@test.com", "Test", "1-9", "99", "passwordReal", rol="paciente")
        coEvery { mockUsuarioDao.obtenerUsuario("test@test.com") } returns usuarioPrueba

        var loginExitoso = true
        viewModel.intentarLogin("test@test.com", "passwordFalsa") { success, _, _ ->
            loginExitoso = success
        }

        testDispatcher.scheduler.advanceUntilIdle()

        assertFalse("El login debió fallar", loginExitoso)
        assertNull("No debería haber usuario en sesión", viewModel.uiState.value.usuarioRegistrado)
    }

    // --- PRUEBA 8: Registro Fallido (Usuario ya existe) ---
    @Test
    fun `registrarUsuario falla si el correo ya existe en BD`() = runTest {
        // Given: Llenamos el formulario correctamente
        viewModel.onNombreChange("Nuevo User")
        viewModel.onCorreoChange("existente@test.com")
        viewModel.onRutChange("12345678-9")
        viewModel.onTelefonoChange("987654321")
        viewModel.onPasswordChange("pass1234")
        viewModel.onPasswordConfirmChange("pass1234")
        viewModel.onAceptoTerminosChange(true)

        coEvery { mockUsuarioDao.obtenerUsuario("existente@test.com") } returns Usuario("existente@test.com", "", "", "", "", rol="")

        var resultado = true
        var mensaje = ""
        viewModel.registrarUsuario { success, msg ->
            resultado = success
            mensaje = msg
        }

        testDispatcher.scheduler.advanceUntilIdle()

        assertFalse("El registro debió fallar por duplicidad", resultado)
        assertEquals("Correo ya existe", mensaje)
        coVerify(exactly = 0) { mockUsuarioDao.insertarUsuario(any()) }
    }

    // --- PRUEBA 9: Agendar Cita ---
    @Test
    fun `agendarCita guarda la cita correctamente`() = runTest {
        val usuario = Usuario("juan@test.com", "Juan", "1-9", "99", "pass", rol="paciente")
        coEvery { mockUsuarioDao.obtenerUsuario("juan@test.com") } returns usuario

        viewModel.intentarLogin("juan@test.com", "pass") { _,_,_ -> }
        testDispatcher.scheduler.advanceUntilIdle()

        var citaAgendada = false
        viewModel.agendarCita("Dr. House", "2025-10-20", "15:00") { success, _ ->
            citaAgendada = success
        }

        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue(citaAgendada)
        coVerify { mockAppointmentDao.insertarCita(any()) }
        coVerify { mockAppointmentDao.obtenerCitasPorUsuario("juan@test.com") }
    }
}