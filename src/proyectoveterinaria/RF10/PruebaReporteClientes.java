/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package proyectoveterinaria.RF10;
/**
 *
 * @author daniel
 */
import modelo.Cliente;
import proyectoveterinaria.GestorClientes;
import proyectoveterinaria.GestorMascotas;
import proyectoveterinaria.GestorEmpleados;
import proyectoveterinaria.GestorCitas;

public class PruebaReporteClientes {

    public static void main(String[] args) {

        GestorClientes gestorClientes = new GestorClientes();
        GestorMascotas gestorMascotas = new GestorMascotas(gestorClientes);
        GestorEmpleados gestorEmpleados = new GestorEmpleados();

        GestorCitas gestorCitas = new GestorCitas(
                gestorMascotas,
                gestorEmpleados
        );

        Cliente cliente1 = new Cliente(
                "11111111", "Maria", "Lopez",
                "987654321", "maria@mail.com", "Av. Lima 123");

        Cliente cliente2 = new Cliente(
                "22222222", "Jose", "Perez",
                "987654322", "jose@mail.com", "Av. Arequipa 456");

        Cliente cliente3 = new Cliente(
                "33333333", "Ana", "Torres",
                "987654323", "ana@mail.com", "Av. Brasil 789");


        gestorClientes.registrar(cliente1);
        gestorClientes.registrar(cliente2);
        gestorClientes.registrar(cliente3);

        cliente1.registrarAtencionFinalizada();
        cliente1.registrarAtencionFinalizada();
        cliente1.registrarAtencionFinalizada();

        cliente2.registrarAtencionFinalizada();
        cliente2.registrarAtencionFinalizada();
        cliente2.registrarAtencionFinalizada();
        cliente2.registrarAtencionFinalizada();
        cliente2.registrarAtencionFinalizada();

        cliente3.registrarAtencionFinalizada();
        cliente3.registrarAtencionFinalizada();


        ReporteClientesFrecuentes reporte =
                new ReporteClientesFrecuentes(gestorClientes);

        Object[][] datos = reporte.generar();

        System.out.println("===== RANKING DE CLIENTES =====");

        for (Object[] fila : datos) {
            System.out.println(
                    "Puesto: " + fila[0]
                    + " | DNI: " + fila[1]
                    + " | Cliente: " + fila[2]
                    + " | Atenciones: " + fila[3]
            );
        }
    }
}

