package com.emily.inmueble;

/*
 * Autor: Emily Salvador
 * Fecha: 22/10/2025
 * Descripción: Clase Oficina, hereda de Local. Representa una oficina
 * que puede pertenecer al sector privado o al gobierno. Tiene un valor
 * de área fijo para calcular el precio de venta.
 */
public class Oficina extends Local {
    private double valorArea = 450;
    private boolean esGobierno;

    public Oficina(int id, int area, String direccion, String tipo, boolean esGobierno) {
        super(id, area, direccion, tipo);
        this.esGobierno = esGobierno;
        calcularPrecioVenta(valorArea);
    }

    // Imprime los datos específicos de la oficina
    public void imprimir() {
        super.imprimir();
        System.out.println("Es del gobierno: " + esGobierno);
        System.out.println("Valor por m2: $" + valorArea);
        System.out.println("Precio venta: $" + precioVenta);
    }
}
