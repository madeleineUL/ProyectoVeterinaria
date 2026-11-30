
package proyectoveterinaria.RF04;

import java.util.Scanner;

public class Registro_Servicios {

    private Servicio[] servicios = new Servicio[100];
    private int contador = 0;

    public void agregarServicio() {

        Scanner sc = new Scanner(System.in);

        if (contador >= servicios.length) {
            System.out.println("No hay espacio para más servicios.");
            return;
        }

        System.out.println("=======================================");
        System.out.println("       REGISTRO DE SERVICIOS");
        System.out.println("=======================================");

        System.out.println("Ingrese el código:");
        String codigo = sc.nextLine();

        if (buscarPorCodigo(codigo) != null) {
            System.out.println("El código ya está registrado.");
            return;
        }

        System.out.println("Ingrese el nombre del servicio:");
        String nombre = sc.nextLine();

        System.out.println("Ingrese el precio base:");
        double precio = Double.parseDouble(sc.nextLine());

        System.out.println("Ingrese la duración estimada en minutos:");
        int duracion = Integer.parseInt(sc.nextLine());

        Servicio nuevoServicio = new Servicio(codigo, nombre, precio, duracion);

        servicios[contador] = nuevoServicio;
        contador++;

        System.out.println("Servicio registrado correctamente.");
    }

    // ---------- Registro para las pruebas ----------
    public boolean registrarServicio(Servicio nuevoServicio) {

        if (contador >= servicios.length) {
            return false;
        }

        if (nuevoServicio == null) {
            return false;
        }

        if (buscarPorCodigo(nuevoServicio.getCodigo()) != null) {
            return false;
        }

        servicios[contador] = nuevoServicio;
        contador++;

        return true;
    }

    public Servicio buscarPorCodigo(String codigo) {

        for (int i = 0; i < contador; i++) {

            if (servicios[i].getCodigo().equals(codigo)) {
                return servicios[i];
            }
        }

        return null;
    }

    public void mostrarServicios() {

        System.out.println("=======================================");
        System.out.println("       LISTA DE SERVICIOS");
        System.out.println("=======================================");

        if (contador == 0) {
            System.out.println("No hay servicios registrados.");
            return;
        }

        for (int i = 0; i < contador; i++) {

            System.out.println("Código: " + servicios[i].getCodigo());
            System.out.println("Nombre: " + servicios[i].getNombre());
            System.out.println("Precio base: S/ " + servicios[i].getPrecioBase());
            System.out.println("Duración: "
                    + servicios[i].getDuracionEstimada() + " minutos");

            System.out.println("---------------------------------------");
        }
    }
}
