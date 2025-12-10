package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code; // e.g. FR001
    private String name;

    @Column(length = 1000)
    private String description;

    private Integer price;
    private Integer stock;

    private String category; // Frutas Frescas, Verduras Orgánicas, etc.
    private String subCategory;

    private String origin; // Valle del Maule, O'Higgins, etc.
    private String imageUrl;
}
