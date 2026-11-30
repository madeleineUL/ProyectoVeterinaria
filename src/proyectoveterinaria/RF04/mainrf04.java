package proyectoveterinaria.RF04;
public class mainrf04 {

    private static int total = 0;
    private static int exitosas = 0;

    public static void main(String[] args) {

        System.out.println("===== PRUEBAS RF04: GESTION DE SERVICIOS VETERINARIOS =====");

        Registro_Servicios registro = new Registro_Servicios();

        // ---------- 1. Buscar en registro vacio ----------
        titulo("1. Buscar servicios");

        verificar("Buscar codigo inexistente devuelve null",
                registro.buscarPorCodigo("S001") == null);

        verificar("Buscar codigo null devuelve null",
                registro.buscarPorCodigo(null) == null);

        // ---------- 2. Registro de servicios ----------
        titulo("2. Registro de servicios");

        System.out.println("REGISTRA UN SERVICIO DE PRUEBA");
        System.out.println("Utiliza el codigo S001 para las siguientes pruebas.");

        registro.agregarServicio();

        Servicio servicio = registro.buscarPorCodigo("S001");

        verificar("Registrar servicio correctamente",
                servicio != null);

        // ---------- 3. Verificar datos ----------
        titulo("3. Verificacion de datos");

        verificar("El codigo es correcto",
                servicio != null && servicio.getCodigo().equals("S001"));

        verificar("El nombre fue registrado",
                servicio != null && servicio.getNombre() != null);

        verificar("El precio fue registrado",
                servicio != null && servicio.getPrecioBase() > 0);

        verificar("La duracion fue registrada",
                servicio != null && servicio.getDuracionEstimada() > 0);

        // ---------- 4. Buscar ----------
        titulo("4. Buscar servicios");

        verificar("Buscar codigo existente",
                registro.buscarPorCodigo("S001") != null);

        verificar("Buscar codigo inexistente",
                registro.buscarPorCodigo("S999") == null);

        // ---------- 5. Mostrar servicios ----------
        titulo("5. Mostrar servicios");

        registro.mostrarServicios();

        verificar("El servicio se encuentra registrado",
                registro.buscarPorCodigo("S001") != null);

        // ---------- 6. Modificar ----------
        titulo("6. Modificar datos del servicio");

        if (servicio != null) {

            servicio.setNombre("Consulta veterinaria");
            servicio.setPrecioBase(60.0);
            servicio.setDuracionEstimada(40);

            verificar("El nombre fue modificado",
                    servicio.getNombre().equals("Consulta veterinaria"));

            verificar("El precio fue modificado",
                    servicio.getPrecioBase() == 60.0);

            verificar("La duracion fue modificada",
                    servicio.getDuracionEstimada() == 40);

            verificar("El codigo se mantiene igual",
                    servicio.getCodigo().equals("S001"));

            // ---------- 7. toString ----------
            titulo("7. Representacion del servicio");

            System.out.println(servicio.toString());

            verificar("toString devuelve los datos del servicio",
                    servicio.toString().equals(
                    "S001 - Consulta veterinaria (S/ 60.0, 40 min)"));
        }

        System.out.println("\n===== RESULTADO: "
                + exitosas + " / " + total
                + " pruebas correctas =====");
    }

    // ---------- Utilidades de prueba ----------

    private static void titulo(String texto) {
        System.out.println("\n--- " + texto + " ---");
    }

    private static void verificar(String descripcion, boolean condicion) {

        total++;

        if (condicion) {
            exitosas++;
        }

        System.out.println((condicion ? "  [OK]    " : "  [FALLO] ")
                + descripcion);
    }
}
