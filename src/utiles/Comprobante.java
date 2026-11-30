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
public abstract class Comprobante {
    protected int numero;
    protected String fecha;
    private Cliente cliente;
    private DetalleComprobante[] detalles = new DetalleComprobante[5];
    private int cantidadDetalles = 0;

    
 
    private double descuento;
    private double igv;
    protected double total;
    protected double subtotal;
    
    public static final double tasaIgv = 0.18;

    public Comprobante(int numero, String fecha, Cliente cliente) {
        this.numero = numero;
        this.fecha = fecha;
        this.cliente = cliente;
    }

    public int getNumero() {
        return numero;
    }

    public String getFecha() {
        return fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getTotal() {
        return total;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public static double getTasaIgv() {
        return tasaIgv;
    }
    
    public int getCantidadDetalles() {
        return cantidadDetalles; 
    }

    
    public boolean agregarDetalle(DetalleComprobante d) {
        if (d == null || d.getCantidad() <= 0 || d.getPrecio() < 0){
            return false;
        }
        if (d.getConcepto() == null || d.getConcepto().trim().isEmpty()){
            return false;
        }

        if (cantidadDetalles == detalles.length){
            ampliarArreglo();
        }
        detalles[cantidadDetalles] = d;
        cantidadDetalles++;
        calcularTotal();
        return true;
    }
    
    
    
    private void ampliarArreglo() {
        DetalleComprobante[] nuevo = new DetalleComprobante[detalles.length * 2];
        for (int i = 0; i < cantidadDetalles; i++) {
            nuevo[i] = detalles[i];
        }
        detalles = nuevo;
    }
    
    public void calcularTotal() {
        double suma = 0;
        double sumaConDescuento = 0;
        
        for (int i = 0; i < cantidadDetalles; i++) {
            suma += detalles[i].getSubtotal();
            if (detalles[i].isAplicaDescuento()){
                sumaConDescuento += detalles[i].getSubtotal();
            }
        }
        subtotal = redondear(suma);
        
        if (cliente == null) {
            descuento = 0;
        } else {
            descuento = redondear(cliente.calcularDescuento(subtotal));
}
        double baseImponible = subtotal - descuento;
        igv = redondear(baseImponible * tasaIgv);
        total = redondear(baseImponible + igv);
    }
    
    private static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
    
     public String validarDatos() {
        if (cliente == null){
            return "El comprobante debe tener un cliente.";
        }
        if (fecha == null || fecha.trim().isEmpty()){
            return "El comprobante debe tener fecha.";
        }
        if (cantidadDetalles == 0){
                return "El comprobante no tiene conceptos.";
        }
        return null;
    }
     
     
     
    public abstract String getSerie();

    public abstract String getTipo();

    public abstract String getDatosCliente();
    
    private static String dinero(double valor) {
        String texto = "" + redondear(valor);

        if (texto.indexOf('.') == texto.length() - 2) {
            texto = texto + "0";
    }
    return "S/ " + texto;    
    }

    /** Numero con formato, por ejemplo B001-000007. */
    public String getNumeroFormateado() {
        return getSerie() + "-" + String.format("%06d", numero);
    }
     
    @Override
    public String toString() {
        return getTipo() + " " + getNumeroFormateado() + " - Total: " + dinero(total);
    }

    public double getIgv() {
        return igv;
    }

    
}
