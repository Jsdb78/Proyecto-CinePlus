/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
//Representa el combo de hotdog con bebida dentro del proyecto.
//Hereda de Combo y mantiene el mismo precio base sin cargos adicionales.

/**
 *
 * @author Jonathan
 */
public class ComboHotdog extends Combo{
    public ComboHotdog(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public double calcularPrecioCombo() {
        return getPrecio();
    }
}
