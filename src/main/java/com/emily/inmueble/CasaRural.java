package com.emily.inmueble;

/*
 * Autor: Emily Salvador
 * Fecha: 22/10/2025
 * Descripción: Clase CasaRural, hereda de Casa y agrega
 * distancia a la capital y altitud. Representa viviendas
 * ubicadas fuera del área urbana con un valor por m² más bajo.
 */
public class CasaRural extends Casa {
    private double valorArea = 200;
    private int distanciaCabera;
    private int altitud;

    // Constructor que inicializa todos los atributos y calcula el precio
    public CasaRural(int id, int area, String direccion, int habitaciones, int banos, int pisos, int distancia, int altitud) {
        super(id, area, direccion, habitaciones, banos, pisos);
        this.distanciaCabera = distancia;
        this.altitud = altitud;
        calcularPrecioVenta(valorArea);
    }

    // Imprime la información completa de la casa rural
    public void imprimir() {
        super.imprimir();
        System.out.println("Distancia a capital: " + distanciaCabera + " km");
        System.out.println("Altitud: " + altitud + " m");
        System.out.println("Valor por m2: $" + valorArea);
        System.out.println("Precio venta: $" + precioVenta);
    }
}
