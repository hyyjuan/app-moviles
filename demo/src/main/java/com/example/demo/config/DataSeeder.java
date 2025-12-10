package com.example.demo.config;

import com.example.demo.model.Categoria;
import com.example.demo.model.Producto;
import com.example.demo.repository.CategoriaRepositorio;
import com.example.demo.repository.ProductoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

        private final CategoriaRepositorio categoriaRepositorio;
        private final ProductoRepositorio productoRepositorio;

        @Override
        public void run(String... args) throws Exception {
                if (categoriaRepositorio.count() == 0) {
                        System.out.println("SEEDER: Inicializando datos de HuertoHogar...");
                        seedData();
                } else {
                        System.out.println("SEEDER: Datos ya existentes, saltando inicialización.");
                }
        }

        private void seedData() {
                // --- CATEGORÍAS ---
                Categoria catFrutas = Categoria.builder()
                                .codigo("FRUTAS")
                                .nombre("Frutas Frescas")
                                .descripcion("Nuestra selección de frutas frescas ofrece una experiencia directa del campo a tu hogar. Cultivadas en el punto óptimo de madurez.")
                                .build();

                Categoria catVerduras = Categoria.builder()
                                .codigo("VERDURAS")
                                .nombre("Verduras Orgánicas")
                                .descripcion("Descubre nuestra gama de verduras orgánicas, cultivadas sin pesticidas ni químicos, garantizando un sabor auténtico.")
                                .build();

                Categoria catOrganicos = Categoria.builder()
                                .codigo("ORGANICOS")
                                .nombre("Productos Orgánicos")
                                .descripcion("Productos elaborados con ingredientes naturales y procesados de manera responsable.")
                                .build();

                Categoria catLacteos = Categoria.builder()
                                .codigo("LACTEOS")
                                .nombre("Productos Lácteos")
                                .descripcion("Productos lácteos de granjas locales, producción responsable y calidad.")
                                .build();

                categoriaRepositorio.saveAll(Arrays.asList(catFrutas, catVerduras, catOrganicos, catLacteos));

                // --- PRODUCTOS ---

                // Frutas
                Producto p1 = Producto.builder()
                                .codigo("FR001")
                                .nombre("Manzanas Fuji")
                                .descripcion("Manzanas Fuji crujientes y dulces, cultivadas en el Valle del Maule.")
                                .precio(1200.0)
                                .stock(150)
                                .categoria(catFrutas)
                                .urlImagen("https://st.depositphotos.com/1090623/2405/i/450/depositphotos_24050275-stock-photo-red-apple.jpg")
                                .build();

                Producto p2 = Producto.builder()
                                .codigo("FR002")
                                .nombre("Naranjas Valencia")
                                .descripcion("Jugosas y ricas en vitamina C, ideales para zumos frescos.")
                                .precio(1000.0)
                                .stock(200)
                                .categoria(catFrutas)
                                .urlImagen("https://st.depositphotos.com/1020618/2544/i/450/depositphotos_25447793-stock-photo-fresh-orange-fruit.jpg")
                                .build();

                Producto p3 = Producto.builder()
                                .codigo("FR003")
                                .nombre("Plátanos Cavendish")
                                .descripcion("Plátanos maduros y dulces, perfectos para el desayuno o como snack.")
                                .precio(800.0)
                                .stock(250)
                                .categoria(catFrutas)
                                .urlImagen("https://st.depositphotos.com/1000141/1959/i/450/depositphotos_19598211-stock-photo-bananas.jpg")
                                .build();

                // Verduras
                Producto p4 = Producto.builder()
                                .codigo("VR001")
                                .nombre("Zanahorias Orgánicas")
                                .descripcion("Zanahorias crujientes cultivadas sin pesticidas en la Región de O'Higgins.")
                                .precio(900.0)
                                .stock(100)
                                .categoria(catVerduras)
                                .urlImagen("https://st.depositphotos.com/1000350/2366/i/450/depositphotos_23662587-stock-photo-fresh-carrots.jpg")
                                .build();

                Producto p5 = Producto.builder()
                                .codigo("VR002")
                                .nombre("Espinacas Frescas")
                                .descripcion("Espinacas frescas y nutritivas. Precio por bolsa de 500g.")
                                .precio(700.0)
                                .stock(80)
                                .categoria(catVerduras)
                                .urlImagen("https://st.depositphotos.com/1020618/3419/i/450/depositphotos_34195743-stock-photo-fresh-spinach-leaves.jpg")
                                .build();

                Producto p6 = Producto.builder()
                                .codigo("VR003")
                                .nombre("Pimientos Tricolores")
                                .descripcion("Pimientos rojos, amarillos y verdes. Ricos en antioxidantes.")
                                .precio(1500.0)
                                .stock(120)
                                .categoria(catVerduras)
                                .urlImagen("https://st4.depositphotos.com/1020618/19972/i/450/depositphotos_199721758-stock-photo-fresh-peppers.jpg")
                                .build();

                Producto pTomate = Producto.builder()
                                .codigo("VR004")
                                .nombre("Tomates Frescos")
                                .descripcion("Tomates rojos y jugosos, ideales para ensaladas y salsas.")
                                .precio(1300.0)
                                .stock(100)
                                .categoria(catVerduras)
                                .urlImagen("https://st.depositphotos.com/1002351/1959/i/600/depositphotos_19593259-stock-photo-tomatoes.jpg")
                                .build();

                // Organicos
                Producto p7 = Producto.builder()
                                .codigo("PO001")
                                .nombre("Miel Orgánica")
                                .descripcion("Miel pura y orgánica producida por apicultores locales. Frasco 500g.")
                                .precio(5000.0)
                                .stock(50)
                                .categoria(catOrganicos)
                                .urlImagen("https://st.depositphotos.com/1000141/2653/i/450/depositphotos_26534959-stock-photo-honey.jpg")
                                .build();

                // Agregar los listados sin detalle para completar
                Producto p8 = Producto.builder()
                                .codigo("PO003")
                                .nombre("Quinua Orgánica")
                                .descripcion("Quinua orgánica de alta calidad, perfecta para ensaladas y guisos.")
                                .precio(3500.0)
                                .stock(40)
                                .categoria(catOrganicos)
                                .urlImagen("https://st.depositphotos.com/1177973/2569/i/450/depositphotos_25695889-stock-photo-quinoa.jpg")
                                .build();

                // Lacteis
                Producto p9 = Producto.builder()
                                .codigo("PL001")
                                .nombre("Leche Entera")
                                .descripcion("Leche entera fresca de granjas locales. 1 Litro.")
                                .precio(1100.0)
                                .stock(100)
                                .categoria(catLacteos)
                                .urlImagen("https://st.depositphotos.com/1063437/4607/i/450/depositphotos_46077555-stock-photo-bottle-of-milk-and-glass.jpg")
                                .build();

                productoRepositorio.saveAll(Arrays.asList(p1, p2, p3, p4, p5, p6, pTomate, p7, p8, p9));

                System.out.println("SEEDER: Datos insertados correctamente.");
        }
}
