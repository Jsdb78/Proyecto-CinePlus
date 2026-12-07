/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
//Representa una función proyectada en una sala normal del proyecto.
//Hereda de FuncionCine, conserva el precio base sin recargos extra e indica
//que pertenece a una sala normal.

/**
 *
 * @author Jonathan
 */
public class FuncionNormal extends FuncionCine {
    
    public FuncionNormal(String pelicula, String horario, String idioma, double precioBase) {
        super(pelicula, horario, idioma, precioBase);
    }

    // Devuelve el precio base tal cual, sin cargos adicionales
    @Override
    public double calcularPrecioBoleto() {
        return getPrecioBase();
    }

    // Indica que esta función corresponde a una sala normal
    @Override
    public String getTipoSalon() {
        return "Sala Normal";
    }
    
}
