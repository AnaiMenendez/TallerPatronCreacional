package com.example.products;

public class ProductoDigital extends Producto {
    private double tamanoMB;
    private String formato;

    public ProductoDigital(String nombre, double precio, double tamanoMB, String formato) {
        super(nombre, precio);
        this.tamanoMB = tamanoMB;
        this.formato = formato;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("[Digital] Tamaño: " + tamanoMB + "MB, Formato: " + formato);
    }
}
