/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectovteterinaria.RF05;

import modelo.Veterinario;
import proyectoveterinaria.RF03.Mascota;
import proyectoveterinaria.RF04.Servicio;

/**
 *
 * @author EQUIPO
 */
public class Cita {
    
    public static final String estadoProgramada = "Programada";
    public static final String estadoEnAtencion = "En Atencion";
    public static final String estadoFinalizada = "Finalizada";
    public static final String estadoCancelada = "Cancelada";

    private int numCorrelativo;
    private Mascota mascota;
    private Veterinario veterinario;
    private String fecha;
    private String hora;
    private String estado;
    private Servicio servicioSolicitado;

    /** Toda cita nace con estado Programada. El numero correlativo lo asigna GestorCitas. */
    public Cita(int numCorrelativo, Mascota mascota, Veterinario veterinario,
                String fecha, String hora, Servicio servicioSolicitado) {
        this.numCorrelativo = numCorrelativo;
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.fecha = fecha;
        this.hora = hora;
        this.servicioSolicitado = servicioSolicitado;
        this.estado = estadoProgramada;
    }

    public int getNumCorrelativo() {
        return numCorrelativo; 
    }
    public Mascota getMascota() {
        return mascota; 
    }
    
    public Veterinario getVeterinario() {
        return veterinario; 
    }
    
    public String getFecha() {
        return fecha; 
    }
    
    public String getHora() {
        return hora; 
    }
    
    public String getEstado() {
        return estado; 
    }
    public Servicio getServicioSolicitado() {
        return servicioSolicitado; 
    }

    // ---------- Gestion de estados ----------

    public String validarCambioEstado(String nuevo) {
        if (nuevo == null){
            return "El estado nuevo es obligatorio.";
        }
        if (estado.equals(estadoFinalizada)){
            return "Una cita finalizada no puede modificarse.";
        }
        if (estado.equals(estadoCancelada)){
            return "Una cita cancelada no puede modificarse.";
        }

        if (estado.equals(estadoProgramada)
                && (nuevo.equals(estadoEnAtencion) || nuevo.equals(estadoCancelada))) {
            return null;
        }
        if (estado.equals(estadoEnAtencion)
                && (nuevo.equals(estadoFinalizada) || nuevo.equals(estadoCancelada))) {
            return null;
        }
        return "No se puede cambiar una cita de '" + estado + "' a '" + nuevo + "'.";
    }

    public boolean cambiarEstado(String nuevo) {
        if (validarCambioEstado(nuevo) != null){
            return false;
        }
        estado = nuevo;
        return true;
    }

    public boolean cancelar() {
        return cambiarEstado(estadoCancelada);
    }

    // ---------- Horario ----------

    public int getInicioEnMinutos() {
        if (hora == null || !hora.matches("\\d{1,2}:\\d{2}")){
            return -1;
        }
        String[] partes = hora.split(":");
        return Integer.parseInt(partes[0]) * 60 + Integer.parseInt(partes[1]);
    }

    public int getFinEnMinutos() {
        int inicio = getInicioEnMinutos();
        if (inicio == -1 || servicioSolicitado == null){
            return -1;
        }
        return inicio + servicioSolicitado.getDuracionEstimada();
    }


    public boolean seCruzaEnHorario(Cita otra) {
        if (otra == null){
            return false;
        }
        if (estado.equals(estadoCancelada) || otra.estado.equals(estadoCancelada)){
            return false;
        }
        if (fecha == null || otra.fecha == null) {
            return false;
        }

        if (!fecha.trim().equals(otra.fecha.trim())) {
            return false;
        }

        int inicioA = getInicioEnMinutos();
        int finA = getFinEnMinutos();
        int inicioB = otra.getInicioEnMinutos();
        int finB = otra.getFinEnMinutos();
        if (inicioA == -1 || finA == -1 || inicioB == -1 || finB == -1){
            return false;
        }

        // Se cruzan si cada una empieza antes de que termine la otra
        return inicioA < finB && inicioB < finA;
    }

    @Override
    public String toString() {
        return "Cita #" + numCorrelativo + " - " + fecha + " " + hora
                + " - " + mascota.getNombre() + " con " + veterinario.getNombre()
                + " (" + estado + ")";
    }
    
}
