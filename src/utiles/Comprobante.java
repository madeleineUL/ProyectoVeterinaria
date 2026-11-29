/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utiles;

/**
 *
 * @author EQUIPO
 */
public abstract class Comprobante {
    protected int numero;
    protected String fecha;
    protected double subtotal;
    protected double igv = 0.18;
    protected double total;

    public Comprobante(int numero, String fecha, double subtotal) {
        this.numero = numero;
        this.fecha = fecha;
        this.subtotal = subtotal;
    }
    
    
    
    
}
