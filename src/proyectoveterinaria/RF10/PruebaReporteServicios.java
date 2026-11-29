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

public class PruebaReporteServicios {

    public static void main(String[] args) {

        GestorClientes gestorClientes = new GestorClientes();

        GestorMascotas gestorMascotas =
                new GestorMascotas(gestorClientes);

        GestorEmpleados gestorEmpleados = new GestorEmpleados();

        GestorServicios gestorServicios = new GestorServicios();

        GestorCitas gestorCitas =
                new GestorCitas(gestorMascotas, gestorEmpleados);

        gestorServicios.cargarPredeterminados();

        Cliente cliente = new Cliente(
                "11111111", "Maria", "Lopez",
                "987654321", "maria@mail.com", "Av. Lima 123"
        );

        System.out.println("===== REGISTRO DE CLIENTE =====");

        boolean clienteRegistrado = gestorClientes.registrar(cliente);

        System.out.println("Cliente registrado: " + clienteRegistrado);

        System.out.println();

        Perro perro = new Perro(
        "M001", "Firulais", "Labrador",
        "Macho", "10/05/2022", 20.0,
        "Activo", cliente
        );

        System.out.println("===== REGISTRO DE MASCOTA =====");

        boolean mascotaRegistrada = gestorMascotas.registrar(perro);

        System.out.println("Mascota registrada: " + mascotaRegistrada);
        System.out.println("Detalle: " + gestorMascotas.getUltimoError());

        Veterinario veterinario = new Veterinario(
                "22222222", "Carlos", "Perez",
                "cperez", "123456", "08:00-18:00"
        );

        gestorEmpleados.registrar(veterinario);

        Servicio consulta =
                gestorServicios.buscarPorCodigo("S001");

        Servicio vacunacion =
                gestorServicios.buscarPorCodigo("S002");

        Servicio bano =
                gestorServicios.buscarPorCodigo("S003");

        System.out.println("===== REGISTRO DE CITAS =====");

        System.out.println(gestorCitas.registrar(new Cita(
                0, perro, veterinario,
                "2026-12-01", "09:00", consulta
        )));

        System.out.println(gestorCitas.registrar(new Cita(
                0, perro, veterinario,
                "2026-12-01", "10:00", vacunacion
        )));

        System.out.println(gestorCitas.registrar(new Cita(
                0, perro, veterinario,
                "2026-12-01", "11:00", consulta
        )));

        System.out.println(gestorCitas.registrar(new Cita(
                0, perro, veterinario,
                "2026-12-01", "12:00", bano
        )));

        System.out.println();
        System.out.println("Cantidad de citas registradas: "
                + gestorCitas.listar().length);

        ReporteServicios reporte =
                new ReporteServicios(gestorCitas, gestorServicios);

        Object[][] datos = reporte.generar();

        System.out.println();
        System.out.println("===== REPORTE DE SERVICIOS =====");

        for (Object[] fila : datos) {

            System.out.println(
                    "Codigo: " + fila[0]
                    + " | Servicio: " + fila[1]
                    + " | Solicitudes: " + fila[2]
            );
        }
    }
}


