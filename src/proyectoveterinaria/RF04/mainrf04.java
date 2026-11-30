package proyectoveterinaria.RF04;

public class mainrf04 {

    private static int total = 0;
    private static int exitosas = 0;

    public static void main(String[] args) {

        System.out.println("===== PRUEBAS RF04: GESTION DE SERVICIOS VETERINARIOS =====");

        Registro_Servicios registro = new Registro_Servicios();

        // ---------- 1. Registro de servicios ----------
        titulo("1. Registro de servicios");

        verificar("Registrar consulta general",
                registro.registrarServicio(
                new Servicio("S001", "Consulta general", 50.0, 30)));

        verificar("Registrar vacunacion",
                registro.registrarServicio(
                new Servicio("S002", "Vacunacion", 35.0, 20)));

        verificar("Registrar desparasitacion",
                registro.registrarServicio(
                new Servicio("S003", "Desparasitacion", 25.0, 15)));

        // ---------- 2. Validaciones ----------
        titulo("2. Validaciones");

        verificar("Rechazar codigo duplicado",
                !registro.registrarServicio(
                new Servicio("S001", "Otro servicio", 100.0, 60)));

        verificar("Rechazar servicio nulo",
                !registro.registrarServicio(null));

        // ---------- 3. Buscar ----------
        titulo("3. Buscar servicios");

        verificar("Buscar codigo existente",
                registro.buscarPorCodigo("S001") != null);

        verificar("Buscar otro codigo existente",
                registro.buscarPorCodigo("S002") != null);

        verificar("Buscar codigo inexistente devuelve null",
                registro.buscarPorCodigo("S999") == null);

        verificar("Buscar con null devuelve null",
                registro.buscarPorCodigo(null) == null);

        // ---------- 4. Verificar datos ----------
        titulo("4. Verificacion de datos");

        Servicio servicio = registro.buscarPorCodigo("S001");

        verificar("El codigo es correcto",
                servicio.getCodigo().equals("S001"));

        verificar("El nombre es correcto",
                servicio.getNombre().equals("Consulta general"));

        verificar("El precio es correcto",
                servicio.getPrecioBase() == 50.0);

        verificar("La duracion es correcta",
                servicio.getDuracionEstimada() == 30);

        // ---------- 5. Mostrar servicios ----------
        titulo("5. Mostrar servicios");

        registro.mostrarServicios();

        verificar("Los tres servicios fueron registrados",
                registro.buscarPorCodigo("S001") != null
                && registro.buscarPorCodigo("S002") != null
                && registro.buscarPorCodigo("S003") != null);

        // ---------- 6. Modificar ----------
        titulo("6. Modificar datos del servicio");

        servicio.setNombre("Consulta veterinaria");
        servicio.setPrecioBase(60.0);
        servicio.setDuracionEstimada(40);

        verificar("Modificar nombre",
                servicio.getNombre().equals("Consulta veterinaria"));

        verificar("Modificar precio",
                servicio.getPrecioBase() == 60.0);

        verificar("Modificar duracion",
                servicio.getDuracionEstimada() == 40);

        verificar("El codigo se mantiene igual",
                servicio.getCodigo().equals("S001"));

        // ---------- 7. toString ----------
        titulo("7. Representacion del servicio");

        System.out.println(servicio.toString());

        verificar("toString devuelve los datos del servicio",
                servicio.toString().equals(
                "S001 - Consulta veterinaria (S/ 60.0, 40 min)"));

        // ---------- 8. Capacidad maxima ----------
        titulo("8. Capacidad maxima de servicios");

        Registro_Servicios registroGrande = new Registro_Servicios();

        boolean todosOk = true;

        for (int i = 0; i < 100; i++) {

            String codigo = "C" + i;

            if (!registroGrande.registrarServicio(
                    new Servicio(codigo, "Servicio" + i, 20.0, 15))) {

                todosOk = false;
            }
        }

        verificar("Se registraron los 100 servicios",
                todosOk);

        verificar("No permite superar la capacidad de 100",
                !registroGrande.registrarServicio(
                new Servicio("C101", "Servicio adicional", 30.0, 20)));

        verificar("El servicio adicional no fue registrado",
                registroGrande.buscarPorCodigo("C101") == null);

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

