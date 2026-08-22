package com.example;

public class Main {
    public static void main(String[] args) {
              // Crear el primer producto
        Product producto1 = new Product("P123", "Laptop", 1200.0, 50);

        // Crear el segundo producto
        Product producto2 = new Product("P456", "Mouse", 25.0, 100);

        // Modificar atributos usando setters
        producto1.setPrice(1100.0);
        producto1.setStock(45);

        producto2.setPrice(30.0);
        producto2.setStock(90);

        
        System.out.println("Producto 1");
        System.out.println("Nombre: " + producto1.getName());
        System.out.println("Precio: " + producto1.getPrice());
        System.out.println("Stock: " + producto1.getStock());

        System.out.println();

        System.out.println("Producto 2");
        System.out.println("Nombre: " + producto2.getName());
        System.out.println("Precio: " + producto2.getPrice());
        System.out.println("Stock: " + producto2.getStock());

        System.out.println();

        
        System.out.println(producto1);
        System.out.println(producto2);
    }
    
    }
