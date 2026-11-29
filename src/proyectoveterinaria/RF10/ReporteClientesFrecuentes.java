/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria.RF10;
import modelo.Cliente;
import modelo.Reporte;
import proyectoveterinaria.GestorClientes;
/**
 *
 * @author daniel
 */
public class ReporteClientesFrecuentes implements Reporte {
  private GestorClientes gestorClientes;

    public ReporteClientesFrecuentes(GestorClientes gestorClientes) {
        this.gestorClientes = gestorClientes;
    }

    @Override
    public Object[][] generar() {

        Cliente[] clientes = gestorClientes.listar();

        // Ordenar clientes de mayor a menor cantidad de atenciones
        for (int i = 0; i < clientes.length - 1; i++) {
            for (int j = 0; j < clientes.length - 1 - i; j++) {

                if (clientes[j].getAtencionesFinalizadas()
                        < clientes[j + 1].getAtencionesFinalizadas()) {

                    Cliente auxiliar = clientes[j];
                    clientes[j] = clientes[j + 1];
                    clientes[j + 1] = auxiliar;
                }
            }
        }

        // Construir la matriz para el reporte
        Object[][] datos = new Object[clientes.length][4];

        for (int i = 0; i < clientes.length; i++) {
            datos[i][0] = i + 1;
            datos[i][1] = clientes[i].getDNI();
            datos[i][2] = clientes[i].getNombre() + " "
                    + clientes[i].getApellido();
            datos[i][3] = clientes[i].getAtencionesFinalizadas();
        }

        return datos;
    }  
}
