/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.HashMap;
// Un HashMap es una estructura de datos en Java que guarda informacion en pares
// de clave y valor (clave -> valor). Funciona como un directorio donde en lugar
// de buscar por posicion (0, 1, 2...), se busca directo por un nombre o codigo
// (la clave) para obtener su dato asociado (el valor)


//Representa una sala de cine dentro del proyecto, con su número, tamaño en filas y
//columnas, y el estado de cada asiento. Implementa Reserva para consultar, 
//apartar y liberar sillas.


/**
 *
 * @author Jonathan
 */
public class Sala implements Reserva{
    private int numeroSala;
    private int filas;
    private int columnas;
    private HashMap<String, Boolean> sillas;

    // Crea la sala con sus dimensiones y deja todas las sillas marcadas como disponibles
    public Sala(int numeroSala, int filas, int columnas) {
        this.numeroSala = numeroSala;
        this.filas = filas;
        this.columnas = columnas;
        this.sillas = new HashMap<String, Boolean>();
        inicializarSillas();
    }

    // Genera los códigos de asiento (como A1, A2, B1...) y los marca en true (libres) 
    private void inicializarSillas() {
        for (int i = 0; i < filas; i++) {
            char letraFila = (char) ('A' + i);
            for (int j = 1; j <= columnas; j++) {
                String codigoSilla = letraFila + String.valueOf(j);
                sillas.put(codigoSilla, true);
            }
        }
    }

    public void limpiarTodasLasSillas(){
        inicializarSillas();
    }
    
    // Revisa si el asiento existe y está libre (true); si no existe o está ocupado, devuelve false
    @Override
    public boolean estaDisponible(String silla) {
        if (!sillas.containsKey(silla)) {
            return false;
        }
        return sillas.get(silla);
    }

    // Si la silla está libre, la marca como ocupada (false) y avisa que sí se pudo apartar
    @Override
    public boolean reservarSilla(String silla) {
        if (estaDisponible(silla)) {
            sillas.put(silla, false);
            return true;
        }
        return false;
    }

    // Marca la silla como libre (true) si existe en el registro de la sala
    @Override
    public void liberarSilla(String silla) {
        if (sillas.containsKey(silla)) {
            sillas.put(silla, true);
        }
    }

    public int getNumeroSala() {
        return numeroSala;
    }

    // Cambia el número de sala
    public void setNumeroSala(int numeroSala) {
        this.numeroSala = numeroSala;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    // Obtiene el mapa completo de sillas y su estado de disponibilidad
    public HashMap<String, Boolean> getSillas() {
        return sillas;
    }
}
