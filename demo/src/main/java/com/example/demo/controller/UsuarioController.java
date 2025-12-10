package com.example.demo.controller;

import com.example.demo.dto.UsuarioDto;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioRepositorio usuarioRepositorio;

    @GetMapping("/mis-datos")
    @PreAuthorize("hasRole('CLIENTE') or hasRole('ADMIN') or hasRole('VENDEDOR')")
    public ResponseEntity<?> misDatos(Authentication auth) {
        try {
            System.out.println("DEBUG: Buscando datos para usuario: " + auth.getName());
            
            Usuario usuario = usuarioRepositorio.findByCorreoElectronico(auth.getName())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado en BBDD para el email: " + auth.getName()));

            UsuarioDto dto = new UsuarioDto(
                    usuario.getId(),
                    usuario.getCorreoElectronico(),
                    usuario.getNombres(),
                    usuario.getApellidos(),
                    usuario.getRol() != null ? usuario.getRol().name() : "CLIENTE");

            return ResponseEntity.ok(dto);
            
        } catch (RuntimeException e) {
            System.err.println("ERROR ERROR: Usuario no encontrado - " + e.getMessage());
            return ResponseEntity.status(404).body("Usuario no encontrado: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("ERROR CRITICO DB: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error interno del servidor: " + e.getMessage());
        }
    }
}
