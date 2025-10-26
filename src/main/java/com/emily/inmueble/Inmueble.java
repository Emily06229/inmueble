package com.emily.inmueble;

/*
 * Autor: Emily Salvador
 * Fecha: 25/10/2025
 * Descripción: Clase Inmueble, clase base que modela los atributos
 * generales de cualquier inmueble. Contiene el identificador,
 * área, dirección y precio de venta. Además, define un método
 * para calcular el precio del inmueble y mostrar sus datos.
 */
public class Inmueble {
    // Atributos que identifica a todos los inmuebles
    protected int identificadorInmobiliario;
    protected int area;
    protected String direccion;
    protected double precioVenta;

    // Constructor que inicializa los atributos principales
    public Inmueble(int identificadorInmobiliario, int area, String direccion) {
        this.identificadorInmobiliario = identificadorInmobiliario;
        this.area = area;
        this.direccion = direccion;
    }

    // Metodo que calcula el precio de venta multiplicando el área por el valor del metro cuadrado
    public double calcularPrecioVenta(double valorArea) {
        this.precioVenta = area * valorArea;
        return precioVenta;
    }

    // Metodo que imprime los datos del inmueble
    public void imprimir() {
        System.out.println("ID: " + identificadorInmobiliario);
        System.out.println("Área: " + area + " m2");
        System.out.println("Dirección: " + direccion);
        System.out.println("Precio venta: $" + precioVenta);
    }
}
