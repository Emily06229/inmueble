package com.emily.inmueble;

/*
 * Autor: Emily Salvador
 * Fecha: 22/10/2025
 * Descripción: Clase Main, se encarga de crear objetos de
 * cada tipo de inmueble para probar la jerarquía de clases
 * y mostrar la información de cada uno en pantalla.
 */
public class Main {
    public static void main(String[] args) {

        // Creación de una casa rural
        CasaRural cr = new CasaRural(1, 100, "Calle Rural 123", 3, 2, 1, 50, 500);
        cr.imprimir();
        System.out.println("------------------------------");

        // Creación de una casa urbana dentro de un conjunto cerrado
        CasaUrbana cu = new CasaUrbana(2, 120, "Calle Urbana 456", 3, 2, 2, true, 500, true, true);
        cu.imprimir();
        System.out.println("------------------------------");

        // Creación de un apartaestudio
        Apartaestudio ap = new Apartaestudio(3, 40, "Av. Estudio 12", 1);
        ap.imprimir();
        System.out.println("------------------------------");

        // Creación de un apartamento familiar
        ApartamentoFamiliar af = new ApartamentoFamiliar(4, 80, "Av. Familiar 22", 3, 2, 300);
        af.imprimir();
        System.out.println("------------------------------");

        // Creación de un local comercial
        LocalComercial lc = new LocalComercial(5, 50, "Centro Comercial X", "CALLE", "Mall X");
        lc.imprimir();
        System.out.println("------------------------------");

        // Creación de una oficina del gobierno
        Oficina of = new Oficina(6, 60, "Av. Gobierno 10", "INTERNO", true);
        of.imprimir();
    }
}
