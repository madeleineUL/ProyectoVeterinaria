/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utiles;

/**
 *
 * @author EQUIPO
 */
public class DescuentoRegular implements Descuento {
    
    private double porcentaje;

    public DescuentoRegular(double porcentaje) {
        this.porcentaje = porcentaje;
    }
    
    public double getPorcentaje(){
        return porcentaje;
    }

    @Override
    public double calcularDescuento(double monto) {
        return monto * porcentaje;
    }
    
}
