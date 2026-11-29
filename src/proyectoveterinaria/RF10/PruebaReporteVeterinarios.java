/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package proyectoveterinaria.RF10;

import modelo.Cliente;
import modelo.Veterinario;
import proyectoveterinaria.GestorClientes;
import proyectoveterinaria.GestorMascotas;
import proyectoveterinaria.GestorEmpleados;
import proyectoveterinaria.GestorServicios;
import proyectoveterinaria.RF03.Perro;
import proyectoveterinaria.RF04.Servicio;
import proyectovteterinaria.RF05.Cita;
import proyectoveterinaria.GestorCitas;

public class PruebaReporteVeterinarios {

    public static void main(String[] args) {

        GestorClientes gestorClientes = new GestorClientes();
        GestorMascotas gestorMascotas = new GestorMascotas(gestorClientes);
        GestorEmpleados gestorEmpleados = new GestorEmpleados();
        GestorServicios gestorServicios = new GestorServicios();

        GestorCitas gestorCitas =
                new GestorCitas(gestorMascotas, gestorEmpleados);

        gestorServicios.cargarPredeterminados();

        Cliente cliente = new Cliente(
                "11111111", "Maria", "Lopez",
                "987654321", "maria@mail.com", "Av. Lima 123"
        );

        gestorClientes.registrar(cliente);

        Perro perro = new Perro(
                "M001", "Firulais", "Labrador",
                "Macho", "10/05/2022", 20.0,
                "Activo", cliente
        );

        gestorMascotas.registrar(perro);

        Veterinario veterinario1 = new Veterinario(
                "22222222", "Carlos", "Perez",
                "cperez", "123456", "08:00-18:00"
        );

        Veterinario veterinario2 = new Veterinario(
                "33333333", "Ana", "Torres",
                "atorres", "123456", "08:00-18:00"
        );

        gestorEmpleados.registrar(veterinario1);
        gestorEmpleados.registrar(veterinario2);

        Servicio consulta = gestorServicios.buscarPorCodigo("S001");
        Servicio vacunacion = gestorServicios.buscarPorCodigo("S002");

        System.out.println("===== REGISTRO DE CITAS =====");

        System.out.println(gestorCitas.registrar(new Cita(
                0, perro, veterinario1, "2026-12-01", "09:00", consulta
        )));

        System.out.println(gestorCitas.registrar(new Cita(
                0, perro, veterinario1, "2026-12-01", "10:00", vacunacion
        )));

        System.out.println(gestorCitas.registrar(new Cita(
                0, perro, veterinario2, "2026-12-01", "09:00", consulta
        )));

        System.out.println(gestorCitas.registrar(new Cita(
                0, perro, veterinario2, "2026-12-01", "10:00", vacunacion
        )));

        gestorCitas.buscarPorNum(1).cambiarEstado(Cita.estadoEnAtencion);
        gestorCitas.buscarPorNum(1).cambiarEstado(Cita.estadoFinalizada);

        gestorCitas.buscarPorNum(2).cambiarEstado(Cita.estadoEnAtencion);
        gestorCitas.buscarPorNum(2).cambiarEstado(Cita.estadoFinalizada);

        gestorCitas.buscarPorNum(3).cambiarEstado(Cita.estadoEnAtencion);
        gestorCitas.buscarPorNum(3).cambiarEstado(Cita.estadoFinalizada);

        ReporteVeterinarios reporte =
                new ReporteVeterinarios(gestorEmpleados, gestorCitas);

        Object[][] datos = reporte.generar();

        System.out.println();
        System.out.println("===== REPORTE DE VETERINARIOS =====");

        for (Object[] fila : datos) {
            System.out.println(
                    "DNI: " + fila[0]
                    + " | Veterinario: " + fila[1]
                    + " | Atenciones: " + fila[2]
            );
        }
    }
}

