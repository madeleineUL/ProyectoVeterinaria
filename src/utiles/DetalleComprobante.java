/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utiles;

/**
 *
 * @author EQUIPO
 */
public class DetalleComprobante {
    
    private String concepto;
    private int cantidad;
    private double precio;   // precio unitario sin el igv

    public DetalleComprobante(String concepto, int cantidad, double precio) {
        this.concepto = concepto;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getConcepto() {
        return concepto; 
    }
    public int getCantidad() {
        return cantidad; 
    }
    public double getPrecio() {
        return precio; 
    }

    public double getSubtotal() {
        return cantidad * precio;
    }

    @Override
    public String toString() {
        return concepto + " x" + cantidad + " @ " + precio;
    }
    
}
