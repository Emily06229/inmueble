package com.emily.inmueble;

/*
 * Autor: Emily Salvador
 * Fecha: 22/10/2025
 * Descripción: Clase Casa, hereda de InmuebleVivienda y representa
 * una vivienda que tiene un número determinado de pisos.
 * Esta clase sirve como base para casas rurales y urbanas.
 */
public class Casa extends InmuebleVivienda {
    protected int numeroPisos;

    // Constructor que inicializa todos los atributos de una casa
    public Casa(int id, int area, String direccion, int habitaciones, int banos, int pisos) {
        super(id, area, direccion, habitaciones, banos);
        this.numeroPisos = pisos;
    }

    // Imprime toda la información de la casa, incluyendo los pisos
    public void imprimir() {
        super.imprimir();
        System.out.println("Número de pisos: " + numeroPisos);
    }
}
