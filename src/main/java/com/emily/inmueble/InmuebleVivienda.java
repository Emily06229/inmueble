package com.emily.inmueble;

/*
 * Autor: Emily Salvador
 * Fecha: 22/10/2025
 * Descripción: Clase abstracta InmuebleVivienda, hereda de Inmueble y
 * agrega atributos específicos de viviendas como número de habitaciones
 * y número de baños. Sirve de base para clases como Casa y Apartamento.
 */
public abstract class InmuebleVivienda extends Inmueble {
    //Atributo que indica cuántas habitaciones tiene la vivienda
    protected int numeroHabitaciones;
    //Atributo que indica cuántos baños tiene la vivienda
    protected int numeroBanos;

    // Constructor que inicializa los atributos comunes y los de vivienda
    public InmuebleVivienda(int id, int area, String direccion, int habitaciones, int banos) {
        super(id, area, direccion);
        this.numeroHabitaciones = habitaciones;
        this.numeroBanos = banos;
    }

    // Metodo que imprime la información de vivienda
    public void imprimir() {
        super.imprimir();
        System.out.println("Habitaciones: " + numeroHabitaciones);
        System.out.println("Baños: " + numeroBanos);
    }
}
