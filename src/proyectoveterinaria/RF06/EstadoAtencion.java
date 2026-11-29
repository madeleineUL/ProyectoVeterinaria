/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria.RF06;

/**
 *
 * @author EQUIPO
 */
public class EstadoAtencion {
    
    private String estado;

    public EstadoAtencion(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public boolean es(String otro) {
        return estado != null && estado.equals(otro);
    }

    @Override
    public String toString() {
        return estado;
    }
    
}
