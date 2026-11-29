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
import proyectoveterinaria.GestorServicios;
import proyectoveterinaria.GestorCitas;
import proyectoveterinaria.RF04.Servicio;
import proyectovteterinaria.RF05.Cita;

public class ReporteServicios implements Reporte {

    private GestorCitas gestorCitas;
    private GestorServicios gestorServicios;

    public ReporteServicios(GestorCitas gestorCitas,
                            GestorServicios gestorServicios) {
        this.gestorCitas = gestorCitas;
        this.gestorServicios = gestorServicios;
    }

    @Override
    public Object[][] generar() {

        Servicio[] servicios = gestorServicios.listar();
        Cita[] citas = gestorCitas.listar();

        Object[][] datos = new Object[servicios.length][3];

        for (int i = 0; i < servicios.length; i++) {

            int cantidadSolicitudes = 0;

            for (int j = 0; j < citas.length; j++) {

                if (citas[j].getServicioSolicitado().getCodigo()
                        .equals(servicios[i].getCodigo())) {

                    cantidadSolicitudes++;
                }
            }

            datos[i][0] = servicios[i].getCodigo();
            datos[i][1] = servicios[i].getNombre();
            datos[i][2] = cantidadSolicitudes;
        }

        for (int i = 0; i < datos.length - 1; i++) {
            for (int j = 0; j < datos.length - 1 - i; j++) {

                int actual = (int) datos[j][2];
                int siguiente = (int) datos[j + 1][2];

                if (actual < siguiente) {

                    Object[] auxiliar = datos[j];
                    datos[j] = datos[j + 1];
                    datos[j + 1] = auxiliar;
                }
            }
        }

        return datos;
    }
}