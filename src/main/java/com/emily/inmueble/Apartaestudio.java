package com.emily.inmueble;

/*
 * Autor: Emily Salvador
 * Fecha: 22/10/2025
 * Descripción: Clase Apartaestudio, hereda de Apartamento.
 * Representa un apartamento pequeño con una sola habitación,
 * ideal para una o dos personas.
 */
public class Apartaestudio extends Apartamento {

    // El apartaestudio siempre tiene 1 habitación y un valor fijo por m²
    public Apartaestudio(int id, int area, String direccion, int banos) {
        super(id, area, direccion, 1, banos, 200);
    }
}
