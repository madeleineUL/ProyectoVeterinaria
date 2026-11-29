/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utiles;
import modelo.Cliente;

/**
 *
 * @author EQUIPO
 */
public class Boleta extends Comprobante {
    
    private String dniCliente;

    public Boleta(int numero, String fecha, Cliente cliente) {
        super(numero, fecha, cliente);
        this.dniCliente = cliente.getDNI();
    }
    
    public String getDniCliente() {
        return dniCliente; 
    }
    
    @Override
    public String validarDatos() {
        String error = super.validarDatos();
        if (error != null){
            return error;
        }
        if (!Validador.dniValido(dniCliente)){
            return "La boleta requiere un DNI de cliente valido (8 digitos).";
        }
        return null;
    }

    @Override
    public String getSerie() {
        return "B001";    
    }

    @Override
    public String getTipo() {
        return "BOLETA";
    }

    @Override
    public String getDatosCliente() {
        return "DNI: " + dniCliente;
    }

    
}
