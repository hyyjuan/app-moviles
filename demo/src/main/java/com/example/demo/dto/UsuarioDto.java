package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UsuarioDto {
    private Long id;
    private String correoElectronico;
    private String nombres;
    private String apellidos;
    private String rol;
}
