package com.example.products;

public class ProductoFisico extends Producto{
    private double peso;
    private String dimensiones;

    public ProductoFisico(String nombre, double precio, double peso, String dimensiones) {
        super(nombre, precio);
        this.peso = peso;
        this.dimensiones = dimensiones;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("[Físico] Peso: " + peso + "kg, Dimensiones: " + dimensiones);
    }
}
