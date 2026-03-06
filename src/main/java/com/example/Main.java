package com.example;

public class Main {

    public static void main(String[] args) {

        // ── Crear dos objetos Product ──────────────────────────────
        Product producto1 = new Product("P123", "Laptop", 1200.0, 50);
        Product producto2 = new Product("P456", "Mouse", 25.99, 200);

        // ── Imprimir estado inicial ────────────────────────────────
        System.out.println("=== Estado inicial ===");
        System.out.println(producto1);
        System.out.println(producto2);

        // ── Usar setters para modificar atributos ──────────────────
        System.out.println("\n=== Modificando productos ===");
        producto1.setPrice(999.99);
        producto1.setStock(45);

        producto2.setName("Mouse Inalámbrico");
        producto2.setPrice(39.99);

        // ── Usar getters para imprimir valores específicos ─────────
        System.out.println("\n=== Valores con getters ===");
        System.out.println("Producto 1 -> ID: " + producto1.getId() + " | Precio: " + producto1.getPrice());
        System.out.println("Producto 2 -> Nombre: " + producto2.getName() + " | Stock: " + producto2.getStock());

        // ── Estado final completo ──────────────────────────────────
        System.out.println("\n=== Estado final ===");
        System.out.println(producto1);
        System.out.println(producto2);

        // ── Probar validación de valores negativos ─────────────────
        System.out.println("\n=== Prueba de validación ===");
        producto1.setPrice(-50);   // debería mostrar error
        producto2.setStock(-10);   // debería mostrar error
        System.out.println(producto1);
        System.out.println(producto2);
    }
}