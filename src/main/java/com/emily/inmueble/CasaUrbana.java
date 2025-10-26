package com.emily.inmueble;

/*
 * Autor: Emily Salvador
 * Fecha: 22/10/2025
 * Descripción: Clase CasaUrbana, hereda de Casa y representa
 * casas ubicadas en la ciudad. Puede ser una casa independiente
 * o dentro de un conjunto cerrado. Incluye atributos como piscina,
 * campos deportivos y valor de administración.
 */
public class CasaUrbana extends Casa {
    private double valorArea;
    private double valorAdministracion;
    private boolean tienePiscina;
    private boolean tieneCamposDeportivos;

    // Constructor que define el valor del m² según el tipo de casa urbana
    public CasaUrbana(int id, int area, String direccion, int habitaciones, int banos, int pisos, boolean enConjunto, double valorAdministracion, boolean piscina, boolean campos) {
        super(id, area, direccion, habitaciones, banos, pisos);
        if(enConjunto){
            this.valorArea = 350;
            this.valorAdministracion = valorAdministracion;
            this.tienePiscina = piscina;
            this.tieneCamposDeportivos = campos;
        } else {
            this.valorArea = 400; // Casa independiente
        }
        calcularPrecioVenta(valorArea);
    }

    // Imprime los detalles completos de la casa urbana
    public void imprimir() {
        super.imprimir();
        System.out.println("Valor por m2: $" + valorArea);
        if(valorArea==350){
            System.out.println("Valor administración: $" + valorAdministracion);
            System.out.println("Piscina: " + tienePiscina);
            System.out.println("Campos deportivos: " + tieneCamposDeportivos);
        }
        System.out.println("Precio venta: $" + precioVenta);
    }
}
