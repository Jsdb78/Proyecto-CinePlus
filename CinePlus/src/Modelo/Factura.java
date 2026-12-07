/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Modelo;
//Define un contrato para cualquier elemento que funcione como factura o cobro
//dentro del proyecto, obligando a indicar cómo sacar el total a pagar y cómo armar
//el texto resumen de la compra.

/**
 *
 * @author Jonathan
 */
public interface Factura {
    // Calcula el monto total a cobrar de la compra
    double calcularTotal();
    
    // Genera el texto con el detalle o resumen de lo que se está cobrando
    String generarResumen();
}
