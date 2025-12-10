package com.example.demo.controller;

import com.example.demo.model.Categoria;
import com.example.demo.repository.CategoriaRepositorio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Categorias", description = "Operaciones sobre categorias de productos")
public class CategoriaController {

    private final CategoriaRepositorio categoriaRepositorio;

    @Operation(summary = "Listar todas las categorías")
    @GetMapping
    public List<Categoria> listarTodas() {
        return categoriaRepositorio.findAll();
    }
}
