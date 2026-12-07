/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
//Clase base abstracta que representa un combo de snacks (como palomitas o hotdog)
//dentro de CinePlus. Guarda su nombre y precio base, y hace que cada tipo de
//combo defina cómo se calcula su precio final.

/**
 *
 * @author Jonathan
 */
public abstract class Combo {
    private String nombre;
    private double precio;

    public Combo(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public abstract double calcularPrecioCombo();

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return nombre + " (L" + calcularPrecioCombo() + ")";
    }
}
