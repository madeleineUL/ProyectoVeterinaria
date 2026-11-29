/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria.RF06;

import utiles.Fechas;

/**
 *
 * @author EQUIPO
 */
public class CambioEstado {

    private EstadoAtencion estadoAnterior;
    private EstadoAtencion estadoNuevo;
    private String fecha;   // dd/MM/yyyy
    private String hora;    // HH:mm

    public CambioEstado(EstadoAtencion estadoAnterior, EstadoAtencion estadoNuevo) {
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
        this.fecha = Fechas.hoy();
        this.hora = Fechas.horaActual();
    }

    public EstadoAtencion getEstadoAnterior() {
        return estadoAnterior; 
    }
    public EstadoAtencion getEstadoNuevo() {
        return estadoNuevo; 
    }
    public String getFecha() {
        return fecha; 
    }
    public String getHora() {
        return hora; 
    }

    @Override
    public String toString() {
        return fecha + " " + hora + ": " + estadoAnterior + " -> " + estadoNuevo;
    }
}
    

