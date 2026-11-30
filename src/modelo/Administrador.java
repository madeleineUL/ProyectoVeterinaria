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
public class Administrador extends Empleado {

    public Administrador(String DNI, String nombre, String apellido, String usuario, String contraseña) {
        super(DNI, nombre, apellido, usuario, contraseña);
    }



    public Object[][] generarReporte(Reporte r) {
        if (r == null) return new Object[0][0];
        return r.generar();
    }    
    
    @Override
    public String getRol() {
        return rolAdministrador;
    }

    @Override
    public String[] getOpcionesMenu() {
        return new String[] {
            opcionEmpleados,
            opcionServicios,
            opcionMedicamentos,   // RF07: el enunciado no asigna este rol; se deja al Administrador
            opcionReportes
      };
    }
    
}
