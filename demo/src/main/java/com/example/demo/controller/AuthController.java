package com.example.demo.controller;

import com.example.demo.model.Rol;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepositorio;
import com.example.demo.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Controlador de Autenticación (API REST).
 *
 * <p>Este controlador maneja el ingreso y registro de usuarios en el sistema.
 * Es el punto de entrada para que la App Móvil obtenga su "Token de seguridad" (JWT).</p>
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // Permite peticiones desde cualquier lugar (App, Web, etc)
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioRepositorio usuarioRepositorio; // Conexión a la Base de Datos de Usuarios
    private final JwtUtil jwtUtil; // Utilidad para crear los Tokens de seguridad

    /**
     * Endpoint de Registro de Usuarios.
     * URL: POST /api/auth/register
     *
     * @param usuario JSON con los datos del nuevo usuario (nombre, correo, contraseña).
     * @return Un token JWT si el registro es exitoso, o error si el correo ya existe.
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Usuario usuario) {
        // Validación: Verificar si el correo ya existe en la BD
        if (usuarioRepositorio.findByCorreoElectronico(usuario.getCorreoElectronico()).isPresent()) {
            return ResponseEntity.badRequest().body("El correo ya está registrado");
        }

        // Asignar rol por defecto CLIENTE si no se especifica uno
        if (usuario.getRol() == null) {
            usuario.setRol(Rol.CLIENTE);
        }

        // Guardar el usuario en la base de datos MySQL
        // (Nota: En un entorno productivo real, aquí se debería "Hashaer" la contraseña)
        Usuario nuevoUsuario = usuarioRepositorio.save(usuario);

        // Generar y devolver el token para que el usuario quede logueado inmediatamente
        String token = jwtUtil.generarToken(nuevoUsuario.getCorreoElectronico(), nuevoUsuario.getRol().name());
        return ResponseEntity.ok(Collections.singletonMap("token", token));
    }

    /**
     * Endpoint de Inicio de Sesión (Login).
     * URL: POST /api/auth/login
     *
     * @param loginRequest Mapa con 'correoElectronico' y 'contrasena'.
     * @return Un JSON {"token": "..."} si las credenciales son correctas.
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
        // Flexibilidad: Acepta 'correoElectronico' (App) o 'email' (Postman)
        String email = loginRequest.getOrDefault("correoElectronico", loginRequest.get("email"));
        String password = loginRequest.getOrDefault("contrasena", loginRequest.get("password"));

        // Buscar usuario en BD
        Usuario usuario = usuarioRepositorio.findByCorreoElectronico(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Verificar contraseña (Comparación directa para prototipo)
        if (!usuario.getContrasena().equals(password)) {
            throw new RuntimeException("Credenciales inválidas");
        }

        // Generar el Token JWT que servirá como "Pasaporte Digital" para las siguientes peticiones
        String token = jwtUtil.generarToken(usuario.getCorreoElectronico(), usuario.getRol().name());

        // Retornar el token al cliente
        return ResponseEntity.ok(Collections.singletonMap("token", token));
    }
}