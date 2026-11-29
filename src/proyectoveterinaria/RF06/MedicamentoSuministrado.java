/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria.RF06;
import proyectoveterinaria.RF03.Medicamento;

/**
 *
 * @author EQUIPO
 */
public class MedicamentoSuministrado {
     private Medicamento medicamento;
    private int cantidad;

    public MedicamentoSuministrado(Medicamento medicamento, int cantidad) {
        this.medicamento = medicamento;
        this.cantidad = cantidad;
    }

    public Medicamento getMedicamento() {
        return medicamento; 
    }
    
    public int getCantidad() {
        return cantidad; 
    }

    public void sumarCantidad(int unidades) {
        cantidad += unidades;
    }

    public double getSubtotal() {
        return medicamento.getPrecioUnitario() * cantidad;
    }

    @Override
    public String toString() {
        return medicamento.getNombre() + " x" + cantidad;
    }
    
}
