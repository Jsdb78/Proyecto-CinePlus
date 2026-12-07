/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Modelo;
//Define las acciones básicas para manejar los asientos en una sala de CinePlus:
//revisar si una silla está libre, apartarla cuando se elige o soltarla si se cancela.

/**
 *
 * @author Jonathan
 */
public interface Reserva {
    // Revisa si una silla específica (por ejemplo, "A1") está libre para elegir
    boolean estaDisponible(String silla);
    
    // Intenta apartar una silla, devuelve true si se pudo reservar o false si ya estaba ocupada
    boolean reservarSilla(String silla);
    
    // Libera una silla que estaba apartada para que vuelva a estar disponible
    void liberarSilla(String silla);
}
