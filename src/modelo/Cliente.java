/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import utiles.Descuento;
import utiles.DescuentoFrecuente;
import utiles.DescuentoRegular;

/**
 *
 * @author daniel
 */
public class Cliente extends Persona {

    private String telefono;
    private String correo;
    private String direccion;
    private int atencionesFinalizadas;
    
    public static final int atencionesFrecuente = 5;
    public static final double porcentajeFrecuente = 0.10;

    public Cliente(String DNI, String nombre, String apellido, String telefono, String correo, String direccion) {
        super(DNI, nombre, apellido);
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.atencionesFinalizadas = 0;   // todo cliente nuevo empieza en 0
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public int getAtencionesFinalizadas() {
        return atencionesFinalizadas;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setApellido(String apellido){
        this.apellido = apellido;
    }

    public void registrarAtencionFinalizada() {
        atencionesFinalizadas++;
    }

    public boolean esFrecuente() {
        return atencionesFinalizadas >= atencionesFrecuente;
    }

    public String getCategoria() {
        if (esFrecuente()) {
            return "Cliente Frecuente";
        } else {
            return "Cliente Regular";
        }    
    }

  
    public double calcularDescuento(double monto) {
        Descuento descuento;

    if (esFrecuente()) {
        descuento = new DescuentoFrecuente(porcentajeFrecuente);
    } else {
        descuento = new DescuentoRegular(0.0);
    }

    return descuento.calcularDescuento(monto);
    }
    
}
