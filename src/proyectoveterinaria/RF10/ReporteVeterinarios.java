/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package proyectoveterinaria.RF10;
/**
 *
 * @author daniel
 */
import modelo.Empleado;
import modelo.Veterinario;
import modelo.Reporte;
import proyectoveterinaria.GestorEmpleados;
import proyectoveterinaria.GestorCitas;
import proyectovteterinaria.RF05.Cita;

public class ReporteVeterinarios implements Reporte {

    private GestorEmpleados gestorEmpleados;
    private GestorCitas gestorCitas;

    public ReporteVeterinarios(GestorEmpleados gestorEmpleados,
                               GestorCitas gestorCitas) {
        this.gestorEmpleados = gestorEmpleados;
        this.gestorCitas = gestorCitas;
    }

    @Override
    public Object[][] generar() {

        Empleado[] empleados = gestorEmpleados.listar();
        Cita[] citas = gestorCitas.listar();

        int cantidadVeterinarios = 0;

        for (int i = 0; i < empleados.length; i++) {
            if (empleados[i] instanceof Veterinario) {
                cantidadVeterinarios++;
            }
        }

        Object[][] datos = new Object[cantidadVeterinarios][3];

        int posicion = 0;

        for (int i = 0; i < empleados.length; i++) {

            if (empleados[i] instanceof Veterinario) {

                Veterinario veterinario = (Veterinario) empleados[i];

                int atenciones = 0;

                for (int j = 0; j < citas.length; j++) {

                    if (citas[j].getVeterinario().getDNI()
                            .equals(veterinario.getDNI())
                            && citas[j].getEstado().equals(Cita.estadoFinalizada)) {

                        atenciones++;
                    }
                }

                datos[posicion][0] = veterinario.getDNI();
                datos[posicion][1] = veterinario.getNombre() + " "
                        + veterinario.getApellido();
                datos[posicion][2] = atenciones;

                posicion++;
            }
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

