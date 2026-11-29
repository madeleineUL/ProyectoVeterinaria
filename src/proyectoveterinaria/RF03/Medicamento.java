/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria.RF03;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 *
 * @author EQUIPO
 */
public class Medicamento {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter
            .ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    private String codigo;
    private String nombre;
    private int stock;
    private double precioUnitario;
    private String fechaVencimiento;   
    private double dosisPorKg;         

    public Medicamento(String codigo, String nombre, int stock, double precioUnitario,
                       String fechaVencimiento, double dosisPorKg) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
        this.fechaVencimiento = fechaVencimiento;
        this.dosisPorKg = dosisPorKg;
    }

    // ---------- Getters ----------

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public double getDosisPorKg() {
        return dosisPorKg;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public void setDosisPorKg(double dosisPorKg) {
        this.dosisPorKg = dosisPorKg;
    }

    // ---------- Inventario ----------
    public boolean estaVencido() {
        try {
            LocalDate vence = LocalDate.parse(fechaVencimiento.trim(), FORMATO);
            return vence.isBefore(LocalDate.now());
        } catch (DateTimeParseException | NullPointerException e) {
            return true;
        }
    }

    
    public boolean hayStock(int cantidad) {
        return cantidad > 0 && stock >= cantidad;
    }

    
    public boolean descontarStock(int cantidad) {
        if (!hayStock(cantidad)){
            return false;
        }
        stock -= cantidad;
        return true;
    }

    public boolean agregarStock(int cantidad) {
        if (cantidad <= 0) return false;
        stock += cantidad;
        return true;
    }

    public String validarUso(int cantidad) {
        if (estaVencido()){
            return "El medicamento " + nombre + " esta vencido (" + fechaVencimiento + ").";
        }
        if (cantidad <= 0){
            return "La cantidad debe ser mayor que 0.";
        }
        if (!hayStock(cantidad)){
            return "Stock insuficiente de " + nombre + ": disponible " + stock + ", solicitado " + cantidad + ".";
        }
        return null;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (stock: " + stock + ", vence: " + fechaVencimiento + ")";
    }
    
}
