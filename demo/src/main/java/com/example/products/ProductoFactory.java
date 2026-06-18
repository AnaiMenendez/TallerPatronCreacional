package com.example.products;

public class ProductoFactory {
    public static Producto crearProducto(String tipo, String nombre, double precio, Object... atributos) {
        if (tipo.equalsIgnoreCase("fisico")) {
            return new ProductoFisico(nombre, precio, (double) atributos[0], (String) atributos[1]);
        } else if (tipo.equalsIgnoreCase("digital")) {
            return new ProductoDigital(nombre, precio, (double) atributos[0], (String) atributos[1]);
        }
        throw new IllegalArgumentException("Tipo de producto desconocido: " + tipo);
    }
}
