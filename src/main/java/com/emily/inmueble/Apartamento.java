package com.emily.inmueble;

/*
 * Autor: Emily Salvador
 * Fecha: 22/10/2025
 * Descripción: Clase Apartamento, hereda de InmuebleVivienda.
 * Representa un inmueble dentro de un edificio y calcula su precio
 * en base al valor por m² asignado. Sirve como base para tipos
 * específicos de apartamentos.
 */
public class Apartamento extends InmuebleVivienda {
    protected double valorArea;

    public Apartamento(int id, int area, String direccion, int habitaciones, int banos, double valorArea) {
        super(id, area, direccion, habitaciones, banos);
        this.valorArea = valorArea;
        calcularPrecioVenta(valorArea);
    }

    // Imprime la información completa del apartamento
    public void imprimir() {
        super.imprimir();
        System.out.println("Valor por m2: $" + valorArea);
        System.out.println("Precio venta: $" + precioVenta);
    }
}
