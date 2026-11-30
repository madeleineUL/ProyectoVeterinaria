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
    private boolean aplicaDescuento;

    public DetalleComprobante(String concepto, int cantidad, double precio) {
        this(concepto, cantidad, precio, false);
    } //no aplica descuento
    
    public DetalleComprobante(String concepto, int cantidad, double precio, boolean aplicaDescuento) {
        this.concepto = concepto;
        this.cantidad = cantidad;
        this.precio = precio;
        this.aplicaDescuento = aplicaDescuento;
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

    public boolean isAplicaDescuento() {
        return aplicaDescuento;
    }
    

    @Override
    public String toString() {
        return concepto + " x" + cantidad + " @ " + precio;
    }
    
}
