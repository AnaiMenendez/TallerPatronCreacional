package com.example;
import com.example.database.DataBaseConnection;
import com.example.products.Producto;
import com.example.products.ProductoFactory;

public class Main {
    public static void main(String[] args) {
        // 1. Probar Singleton
        DataBaseConnection db = DataBaseConnection.getInstance();
        db.query("SELECT * FROM inventario");

        // 2. Probar Factory (Decisión en tiempo de ejecución)
        Producto libroFisico = ProductoFactory.crearProducto("fisico", "Cien años de soledad", 25.0, 0.5, "20x15cm");
        Producto softwareDigital = ProductoFactory.crearProducto("digital", "IntelliJ IDEA", 0.0, 850.0, ".exe");

        libroFisico.mostrarDetalles();
    }
}