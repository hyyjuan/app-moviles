package com.example.demo.controller;

import com.example.demo.model.Categoria;
import com.example.demo.model.Product;
import com.example.demo.model.Producto;
import com.example.demo.repository.CategoriaRepositorio;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.ProductoRepositorio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/migration")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Migracion", description = "Herramientas para migrar datos de versiones antiguas")
public class MigrationController {

    private final ProductRepository productRepository; // Legacy (English)
    private final ProductoRepositorio productoRepositorio; // New (Spanish)
    private final CategoriaRepositorio categoriaRepositorio; // New Categories

    @Operation(summary = "Migrar productos de la tabla 'products' a 'productos'")
    @PostMapping("/migrate-products")
    public ResponseEntity<List<String>> migrateProducts() {
        List<String> logs = new ArrayList<>();
        List<Product> legacyProducts = productRepository.findAll();

        if (legacyProducts.isEmpty()) {
            logs.add("No se encontraron productos en la tabla antigua (products).");
            return ResponseEntity.ok(logs);
        }

        logs.add("Iniciando migración de " + legacyProducts.size() + " productos...");

        for (Product oldP : legacyProducts) {
            try {
                // 1. Resolver Categoría
                String catName = oldP.getCategory() != null ? oldP.getCategory() : "Sin Categoría";
                // Normalizar código de categoría (ej: "Frutas Frescas" -> "FRUTAS_FRESCAS")
                String catCode = catName.toUpperCase().replace(" ", "_");

                Categoria categoria = categoriaRepositorio.findByCodigo(catCode)
                        .orElseGet(() -> {
                            logs.add("Creando nueva categoría: " + catName);
                            Categoria newCat = Categoria.builder()
                                    .codigo(catCode)
                                    .nombre(catName)
                                    .descripcion("Categoría migrada automáticamente")
                                    .build();
                            return categoriaRepositorio.save(newCat);
                        });

                // 2. Verificar duplicados (por código generado)
                String newCode = oldP.getCode() != null ? oldP.getCode() : "MIG-" + oldP.getId();
                // Check if product already exists (by code is tricky if they are different
                // tables, verify manually?)
                // Assuming simple migration: Just insert. If code unique constraint fails, we
                // catch it.

                // 3. Mapear y Guardar
                Producto newP = Producto.builder()
                        .codigo(newCode)
                        .nombre(oldP.getName())
                        .descripcion(oldP.getDescription())
                        .precio(oldP.getPrice() != null ? oldP.getPrice().doubleValue() : 0.0)
                        .stock(oldP.getStock() != null ? oldP.getStock() : 0)
                        .stockCritico(10) // Valor por defecto
                        .enOferta(false)
                        .urlImagen(oldP.getImageUrl())
                        .categoria(categoria)
                        .build();

                productoRepositorio.save(newP);
                logs.add("Migrado: " + oldP.getName());

            } catch (Exception e) {
                logs.add("ERROR migrando " + oldP.getName() + ": " + e.getMessage());
            }
        }

        logs.add("Migración finalizada.");
        return ResponseEntity.ok(logs);
    }
}
