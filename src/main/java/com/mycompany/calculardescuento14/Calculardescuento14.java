/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculardescuento14;

/**
 *
 * @author Usuario
 */
public class Calculardescuento14 {
       
       public static void main(String[] args) {
        double monto1 = 200.0;
        double monto2 = 150.0;

        // Llamada con solo montoTotal (10% por defecto)
        double descuento1 = calcularDescuento(monto1);
        double total1 = monto1 - descuento1;

        System.out.println("Descuento aplicado (10% por defecto): $" + descuento1);
        System.out.println("Monto final a pagar: $" + total1);

        // Llamada con montoTotal y porcentaje explícito (15%)
        double descuento2 = calcularDescuento(monto2, 15);
        double total2 = monto2 - descuento2;

        System.out.println("Descuento aplicado (15%): $" + descuento2);
        System.out.println("Monto final a pagar: $" + total2);
    }

    // Métodos 
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100);
    }

    public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10);
    }
}