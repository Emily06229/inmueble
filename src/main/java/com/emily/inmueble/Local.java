package com.emily.inmueble;

/*
 * Autor: Emily Salvador
 * Fecha: 22/10/2025
 * Descripción: Clase Local, hereda de Inmueble y representa
 * un espacio destinado a actividades comerciales u oficinas.
 * Incluye el tipo de local (INTERNO o CALLE).
 */
public class Local extends Inmueble {
    protected String tipoLocal;

    public Local(int id, int area, String direccion, String tipo) {
        super(id, area, direccion);
        this.tipoLocal = tipo;
    }

    // Imprime la información general del local
    public void imprimir() {
        super.imprimir();
        System.out.println("Tipo de local: " + tipoLocal);
    }
}
