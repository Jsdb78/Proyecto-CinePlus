/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;
//Un ArrayList funciona como una lista que ajusta su tamaño sola mientras 
//agregamos o quitamos datos. Lo usamos para guardar las sillas que el usuario 
//va seleccionando porque la cantidad de boletos puede variar en cada compra.

//Reúne toda la información de una compra en CinePlus: la función elegida, la sala,
//cuántos boletos se llevan, qué asientos se apartaron y los combos de snacks.
//Implementa Factura para calcular el total a pagar y armar el ticket resumen.

/**
 *
 * @author Jonathan
 */
public class Venta implements Factura{
    private FuncionCine funcion;
    private Sala sala;
    private int cantidadBoletos;
    private ArrayList<String> sillasSeleccionadas;
    private ComboPalomitas comboPalomitas;
    private int cantPalomitas;
    private ComboHotdog comboHotdog;
    private int cantHotdog;

    // Crea una venta con toda la información de la compra actual
    public Venta(FuncionCine funcion, Sala sala, int cantidadBoletos,
                 ArrayList<String> sillasSeleccionadas,
                 ComboPalomitas comboPalomitas, int cantPalomitas,
                 ComboHotdog comboHotdog, int cantHotdog) {
        this.funcion = funcion;
        this.sala = sala;
        this.cantidadBoletos = cantidadBoletos;
        this.sillasSeleccionadas = sillasSeleccionadas;
        this.comboPalomitas = comboPalomitas;
        this.cantPalomitas = cantPalomitas;
        this.comboHotdog = comboHotdog;
        this.cantHotdog = cantHotdog;
    }

    // Calculo del total sumando boletos + (precio de cada combo * su cantidad)
    @Override
    public double calcularTotal() {
        double totalBoletos = 0;
        if (funcion != null) {
            totalBoletos = funcion.calcularPrecioBoleto() * cantidadBoletos;
        }

        double totalCombos = 0;
        if (comboPalomitas != null && cantPalomitas > 0) {
            totalCombos = totalCombos + (comboPalomitas.calcularPrecioCombo() * cantPalomitas);
        }
        if (comboHotdog != null && cantHotdog > 0) {
            totalCombos = totalCombos + (comboHotdog.calcularPrecioCombo() * cantHotdog);
        }

        return totalBoletos + totalCombos;
    }

    // Resumen final indicando cuantos combos de cada tipo se llevaron
    @Override
    public String generarResumen() {
        String listaSillas = "Ninguna";
        if (sillasSeleccionadas != null && sillasSeleccionadas.size() > 0) {
            listaSillas = "";
            for (int i = 0; i < sillasSeleccionadas.size(); i++) {
                listaSillas = listaSillas + sillasSeleccionadas.get(i);
                if (i < sillasSeleccionadas.size() - 1) {
                    listaSillas = listaSillas + ", ";
                }
            }
        }

        boolean llevaPalomitas = (comboPalomitas != null && cantPalomitas > 0);
        boolean llevaHotdog = (comboHotdog != null && cantHotdog > 0);

        String combosTexto = "Ninguno";
        if (llevaPalomitas && llevaHotdog) {
            combosTexto = cantPalomitas + "x " + comboPalomitas.getNombre() + ", "
                        + cantHotdog + "x " + comboHotdog.getNombre();
        } else if (llevaPalomitas) {
            combosTexto = cantPalomitas + "x " + comboPalomitas.getNombre();
        } else if (llevaHotdog) {
            combosTexto = cantHotdog + "x " + comboHotdog.getNombre();
        }

        String resumen = "*** TICKET CINEPLUS ***\n";
        if (funcion != null) {
            resumen = resumen + "Pelicula: " + funcion.getPelicula() + "\n";
            resumen = resumen + "Tipo de funcion: " + funcion.getTipoSalon() + "\n";
            resumen = resumen + "Horario: " + funcion.getHorario() + "\n";
            resumen = resumen + "Idioma: " + funcion.getIdioma() + "\n";
        }
        if (sala != null) {
            resumen = resumen + "Sala: #" + sala.getNumeroSala() + "\n";
        }
        resumen = resumen + "Cantidad de boletos: " + cantidadBoletos + "\n";
        resumen = resumen + "Sillas: " + listaSillas + "\n";
        resumen = resumen + "Combos: " + combosTexto + "\n";
        resumen = resumen + "-----------------------------\n";
        resumen = resumen + "TOTAL A PAGAR: " + String.format("%.2f", calcularTotal());

        return resumen;
    }

    //Getters y Setters
    public FuncionCine getFuncion() {
        return funcion;
    }

    public void setFuncion(FuncionCine funcion) {
        this.funcion = funcion;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public int getCantidadBoletos() {
        return cantidadBoletos;
    }

    public void setCantidadBoletos(int cantidadBoletos) {
        this.cantidadBoletos = cantidadBoletos;
    }

    public ArrayList<String> getSillasSeleccionadas() {
        return sillasSeleccionadas;
    }

    public void setSillasSeleccionadas(ArrayList<String> sillasSeleccionadas) {
        this.sillasSeleccionadas = sillasSeleccionadas;
    }

    public ComboPalomitas getComboPalomitas() {
        return comboPalomitas;
    }

    public void setComboPalomitas(ComboPalomitas comboPalomitas) {
        this.comboPalomitas = comboPalomitas;
    }

    public int getCantPalomitas() {
        return cantPalomitas;
    }

    public void setCantPalomitas(int cantPalomitas) {
        this.cantPalomitas = cantPalomitas;
    }

    public ComboHotdog getComboHotdog() {
        return comboHotdog;
    }

    public void setComboHotdog(ComboHotdog comboHotdog) {
        this.comboHotdog = comboHotdog;
    }

    public int getCantHotdog() {
        return cantHotdog;
    }

    public void setCantHotdog(int cantHotdog) {
        this.cantHotdog = cantHotdog;
    }
}
