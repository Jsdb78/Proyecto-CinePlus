/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Jonathan
 */
public class FuncionVIP extends FuncionCine {
    public FuncionVIP(String pelicula, String horario, String idioma, double precioBase) {
        super(pelicula, horario, idioma, precioBase);
    }

    // Suma 75.0 al precio base para calcular el costo final del boleto VIP por 
    //sus servicios adicionales.
    @Override
    public double calcularPrecioBoleto() {
        return getPrecioBase() + 75.0;
    }

    // Indica que esta función corresponde a una sala VIP
    @Override
    public String getTipoSalon() {
        return "Sala VIP";
    }
}
