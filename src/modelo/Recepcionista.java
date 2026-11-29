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
public class Recepcionista extends Empleado {

    public Recepcionista(String DNI, String nombre, String apellido, String usuario, String contraseña) {
        super(DNI, nombre, apellido, usuario, contraseña);
    }


    
    
    @Override
    public String getRol() {
        return rolRecepcion;
    }   

    @Override
    public String[] getOpcionesMenu() {
        return new String[] {
            "Gestionar clientes",
            "Gestionar mascotas",
            "Programar citas"
        };
    }

    
}
