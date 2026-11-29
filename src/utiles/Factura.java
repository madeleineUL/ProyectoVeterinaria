/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utiles;
import modelo.Cliente;
import utiles.Validador;

/**
 *
 * @author EQUIPO
 */
public class Factura extends Comprobante {
    private String ruc;
    private String razonSocial;

    public Factura(int numero, String fecha, Cliente cliente,String ruc, String razonSocial) {
    super(numero, fecha, cliente);
    this.ruc = ruc;
    this.razonSocial = razonSocial;
    }

    public String getRuc() {
        return ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }
    
    @Override
    public String validarDatos() {
        String error = super.validarDatos();
        if (error != null){
            return error;
        }
        if (!Validador.rucValido(ruc)){
            return "La factura requiere un RUC valido (11 digitos).";
        }
        if (Validador.esVacio(razonSocial)){
            return "La factura requiere la razon social.";
        }
        return null;
    }

    @Override
    public String getSerie() {
        return "F001";
    }

    @Override
    public String getTipo() {
        return "FACTURA";
    }

    @Override
    public String getDatosCliente() {
        return "RUC: " + ruc + "\nRazon social: " + razonSocial;
    }

}
