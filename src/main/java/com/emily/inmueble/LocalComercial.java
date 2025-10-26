package com.emily.inmueble;

/*
 * Autor: Emily Salvador
 * Fecha: 22/10/2025
 * Descripción: Clase LocalComercial, hereda de Local y agrega
 * el nombre del centro comercial donde se ubica. Representa
 * locales destinados a la venta de productos o servicios.
 */
public class LocalComercial extends Local {
    private double valorArea = 400;
    private String centroComercial;

    public LocalComercial(int id, int area, String direccion, String tipo, String centro) {
        super(id, area, direccion, tipo);
        this.centroComercial = centro;
        calcularPrecioVenta(valorArea);
    }

    // Imprime todos los datos del local comercial
    public void imprimir() {
        super.imprimir();
        System.out.println("Centro comercial: " + centroComercial);
        System.out.println("Valor por m2: $" + valorArea);
        System.out.println("Precio venta: $" + precioVenta);
    }
}
