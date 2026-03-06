package com.example;

public class Product {

    // Atributos de instancia
    private String id;
    private String name;
    private double price;
    private int stock;

    // Constructor
    public Product(String id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        setPrice(price);   // usamos setter para aplicar validación
        setStock(stock);   // usamos setter para aplicar validación
    }

    // ─── Getters ────────────────────────────────────────────────

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    // ─── Setters ─────────────────────────────────────────────────

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Validación: el precio no puede ser negativo
    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("Error: el precio no puede ser negativo. Se asigna 0.0.");
            this.price = 0.0;
        } else {
            this.price = price;
        }
    }

    // Validación: el stock no puede ser negativo
    public void setStock(int stock) {
        if (stock < 0) {
            System.out.println("Error: el stock no puede ser negativo. Se asigna 0.");
            this.stock = 0;
        } else {
            this.stock = stock;
        }
    }

    // ─── toString ────────────────────────────────────────────────

    @Override
    public String toString() {
        return "Producto [ID: " + id + ", Nombre: " + name +
               ", Precio: " + price + ", Stock: " + stock + "]";
    }
}
