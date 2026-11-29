/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package proyectoveterinaria.RF10;

import modelo.Cliente;
import utiles.Boleta;
import utiles.Factura;
import utiles.Comprobante;
import utiles.DetalleComprobante;
import proyectoveterinaria.GestorComprobantes;

public class PruebaReporteIngresos {

    public static void main(String[] args) {

        GestorComprobantes gestor = new GestorComprobantes();

        Cliente cliente1 = new Cliente(
                "11111111", "Maria", "Lopez",
                "987654321", "maria@mail.com", "Av. Lima 123"
        );

        Cliente cliente2 = new Cliente(
                "22222222", "Jose", "Perez",
                "987654322", "jose@mail.com", "Av. Peru 456"
        );

        Boleta b1 = new Boleta(1, "01/12/2026", cliente1);
        b1.agregarDetalle(new DetalleComprobante("Consulta", 1, 100));

        Boleta b2 = new Boleta(2, "02/12/2026", cliente1);
        b2.agregarDetalle(new DetalleComprobante("Vacunacion", 1, 50));

        Factura f1 = new Factura(3, "01/12/2026", cliente2,"20123456789", "Empresa Peru SAC");

        f1.agregarDetalle(new DetalleComprobante("Cirugia", 1, 200));

        Factura f2 = new Factura(4, "01/12/2026", cliente2,"20123456789", "Empresa Peru SAC");

        f2.agregarDetalle(new DetalleComprobante("Hospitalizacion", 1, 150));

        System.out.println("===== REGISTRO DE COMPROBANTES =====");

        System.out.println("Boleta 1: " + gestor.registrar(b1));
        System.out.println("Boleta 2: " + gestor.registrar(b2));
        System.out.println("Factura 1: " + gestor.registrar(f1));
        System.out.println("Factura 2: " + gestor.registrar(f2));

        ReporteIngresos reporte = new ReporteIngresos(gestor);

        Object[][] datos = reporte.generar();

        System.out.println("\n===== REPORTE DE INGRESOS =====");

        System.out.printf("%-15s %-20s %-15s%n",
                "Fecha", "Comprobantes", "Ingresos");

        for (int i = 0; i < datos.length; i++) {

            System.out.printf("%-15s %-20s S/ %.2f%n",
                    datos[i][0],
                    datos[i][1],
                    datos[i][2]);
        }
    }
}
