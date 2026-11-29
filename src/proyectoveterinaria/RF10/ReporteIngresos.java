/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package proyectoveterinaria.RF10;
/**
 *
 * @author daniel
 */
import modelo.Reporte;
import utiles.Comprobante;
import proyectoveterinaria.GestorComprobantes;

public class ReporteIngresos implements Reporte {

    private GestorComprobantes gestorComprobantes;

    public ReporteIngresos(GestorComprobantes gestorComprobantes) {
        this.gestorComprobantes = gestorComprobantes;
    }

    @Override
    public Object[][] generar() {

        Comprobante[] comprobantes = gestorComprobantes.listar();

        String[] fechas = new String[comprobantes.length];
        double[] ingresos = new double[comprobantes.length];
        int[] cantidades = new int[comprobantes.length];

        int cantidadFechas = 0;

        for (int i = 0; i < comprobantes.length; i++) {

            String fecha = comprobantes[i].getFecha();
            int posicion = -1;

            for (int j = 0; j < cantidadFechas; j++) {

                if (fechas[j].equals(fecha)) {
                    posicion = j;
                    break;
                }
            }

            if (posicion == -1) {

                fechas[cantidadFechas] = fecha;
                ingresos[cantidadFechas] = comprobantes[i].getTotal();
                cantidades[cantidadFechas] = 1;

                cantidadFechas++;

            } else {

                ingresos[posicion] += comprobantes[i].getTotal();
                cantidades[posicion]++;
            }
        }

        Object[][] datos = new Object[cantidadFechas][3];

        for (int i = 0; i < cantidadFechas; i++) {

            datos[i][0] = fechas[i];
            datos[i][1] = cantidades[i];
            datos[i][2] = Math.round(ingresos[i] * 100.0) / 100.0;
        }

        return datos;
    }
}

