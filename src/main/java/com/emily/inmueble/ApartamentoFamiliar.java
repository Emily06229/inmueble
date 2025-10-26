package com.emily.inmueble;

/*
 * Autor: Emily Salvador
 * Fecha: 22/10/2025
 * Descripción: Clase ApartamentoFamiliar, hereda de Apartamento.
 * Representa un apartamento con varias habitaciones, pensado
 * para familias. Incluye un valor de administración mensual.
 */
public class ApartamentoFamiliar extends Apartamento {
    private int valorAdministracion;

    public ApartamentoFamiliar(int id, int area, String direccion, int habitaciones, int banos, int valorAdministracion) {
        super(id, area, direccion, habitaciones, banos, 300);
        this.valorAdministracion = valorAdministracion;
    }

    // Imprime toda la información del apartamento familiar
    public void imprimir() {
        super.imprimir();
        System.out.println("Valor administración: $" + valorAdministracion);
    }
}
