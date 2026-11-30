/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import modelo.Empleado;

/**
 *
 * @author EQUIPO
 */
public class Veterinario extends Empleado {

    private String horario;

    public Veterinario(String DNI, String nombre, String apellido, String usuario, String contraseña,String horario) {
        super(DNI, nombre, apellido, usuario, contraseña);
        this.horario = horario;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }
    
     private int[] leerHorario() {
        if (horario == null || !horario.matches("\\d{1,2}:\\d{2}-\\d{1,2}:\\d{2}")) return null;
        String[] partes = horario.split("-");
        int inicio = Integer.parseInt(partes[0].split(":")[0]);
        int fin = Integer.parseInt(partes[1].split(":")[0]);
        if (inicio >= fin || inicio < 0 || fin > 24){
            return null;
        }
        return new int[] { inicio, fin };
    }

    public boolean estaDisponible(String fecha,  int hora){
           int[] rango = leerHorario();
        if (rango == null){
            return false;
        }
        return hora >= rango[0] && hora < rango[1]; 
    }
    
      public boolean estaDisponible(String fecha, int inicioEnMinutos, int finEnMinutos) {
        int[] rango = leerHorario();
        if (rango == null){
            return false;
        }
        return inicioEnMinutos >= rango[0] * 60 && finEnMinutos <= rango[1] * 60;
    }
    
    @Override
    public String getRol() {
        return rolVeterinario;
    }

    @Override
    public String[] getOpcionesMenu() {
        return new String[] {
            "Registrar diagnosticos",
            "Registrar tratamientos",
            "Finalizar atenciones"
        };
    }
 
    
}
