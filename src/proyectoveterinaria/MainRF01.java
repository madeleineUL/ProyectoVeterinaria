/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria;

import modelo.Administrador;
import modelo.Empleado;
import modelo.Recepcionista;
import modelo.Veterinario;

/**
 *
 * @author EQUIPO
 */
public class MainRF01 {
    private static int total = 0;
    private static int exitosas = 0;

    public static void main(String[] args) {
        GestorEmpleados gestor = new GestorEmpleados();

        System.out.println("===== PRUEBAS RF01: GESTION DE PERSONAL =====");

        // ---------- 1. Registro valido ----------
        titulo("1. Registro de empleados validos");
        Administrador admin = new Administrador("12345678", "Admin", "Sistema", "admin", "1234");
        boolean adminOk = gestor.registrar(admin);
        String errorAdmin = gestor.getUltimoError();
        verificar("Registrar Administrador por defecto", adminOk);
        if (!adminOk) {
            System.out.println("\n  No se pudo registrar al administrador. Causa: " + errorAdmin);
            System.out.println("  Rol devuelto por getRol(): " + admin.getRol());
            System.out.println("  Revisa getRol() en Administrador y las reglas de Validador. Prueba detenida.");
            return;
        }
        esperarOk(gestor, "Registrar Recepcionista",
                gestor.registrar(new Recepcionista("23456789", "Luis", "Rojas", "lrojas", "abcd")));
        esperarOk(gestor, "Registrar Veterinario",
                gestor.registrar(new Veterinario("34567890", "Ana", "Torres", "atorres", "vet1", "08:00-14:00")));
        verificar("Cantidad = 3", gestor.getCantidad() == 3);

        // ---------- 2. Validaciones ----------
        titulo("2. Validaciones (todas deben ser rechazadas)");
        esperarError(gestor, "DNI duplicado",
                gestor.registrar(new Recepcionista("12345678", "Otro", "Nombre", "otro1", "1234")));
        esperarError(gestor, "Usuario repetido",
                gestor.registrar(new Recepcionista("45678901", "Otro", "Nombre", "admin", "1234")));
        esperarError(gestor, "Usuario repetido con otras mayusculas",
                gestor.registrar(new Recepcionista("45678901", "Otro", "Nombre", "ADMIN", "1234")));
        esperarError(gestor, "DNI con menos de 8 digitos",
                gestor.registrar(new Recepcionista("123", "Otro", "Nombre", "otro2", "1234")));
        esperarError(gestor, "DNI con letras",
                gestor.registrar(new Recepcionista("1234567A", "Otro", "Nombre", "otro3", "1234")));
        esperarError(gestor, "Nombre vacio",
                gestor.registrar(new Recepcionista("45678901", "  ", "Nombre", "otro4", "1234")));
        esperarError(gestor, "Usuario muy corto",
                gestor.registrar(new Recepcionista("45678901", "Otro", "Nombre", "ab", "1234")));
        esperarError(gestor, "Contrasena muy corta",
                gestor.registrar(new Recepcionista("45678901", "Otro", "Nombre", "otro5", "12")));
        esperarError(gestor, "Empleado nulo", gestor.registrar(null));
        verificar("Cantidad sigue en 3", gestor.getCantidad() == 3);

        // ---------- 3. Autenticacion (RF11) ----------
        titulo("3. Autenticacion");
        Empleado logueado = gestor.autenticar("admin", "1234");
        verificar("Login correcto devuelve empleado", logueado != null);
        verificar("El rol del login es Administrador",
                logueado != null && logueado.getRol().equals("Administrador"));
        verificar("Contrasena incorrecta devuelve null", gestor.autenticar("admin", "9999") == null);
        verificar("Usuario inexistente devuelve null", gestor.autenticar("nadie", "1234") == null);
        verificar("Argumentos nulos devuelven null", gestor.autenticar(null, null) == null);
        verificar("Usuario no distingue mayusculas", gestor.autenticar("LROJAS", "abcd") != null);

        // ---------- 4. Polimorfismo de rol y menu ----------
        titulo("4. Polimorfismo (rol y opciones de menu)");
        Empleado[] todos = gestor.listar();
        for (int i = 0; i < todos.length; i++) {
            System.out.println("   " + todos[i] + " -> menu: " + String.join(" | ", todos[i].getOpcionesMenu()));
        }
        verificar("Administrador tiene 3 opciones", cantidadOpciones(gestor, "12345678") == 3);
        verificar("Recepcionista tiene 3 opciones", cantidadOpciones(gestor, "23456789") == 3);
        verificar("Veterinario tiene 3 opciones", cantidadOpciones(gestor, "34567890") == 3);

        // ---------- 5. Listar por rol (RF05) ----------
        titulo("5. Listar por rol");
        verificar("Hay 1 Veterinario", gestor.listarPorRol("Veterinario").length == 1);
        verificar("Hay 1 Recepcionista", gestor.listarPorRol("Recepcionista").length == 1);
        verificar("Rol inexistente devuelve arreglo vacio", gestor.listarPorRol("Cocinero").length == 0);

        // ---------- 6. Disponibilidad del veterinario ----------
        titulo("6. Disponibilidad del veterinario (08:00-14:00)");
        Empleado buscado = gestor.buscarPorDNI("34567890");
        if (buscado instanceof Veterinario) {
            Veterinario vet = (Veterinario) buscado;
            verificar("A las 9 esta disponible", vet.estaDisponible("2026-12-01", 9));
            verificar("A las 8 esta disponible (limite inicial)", vet.estaDisponible("2026-12-01", 8));
            verificar("A las 14 NO esta disponible (limite final)", !vet.estaDisponible("2026-12-01", 14));
            verificar("A las 7 NO esta disponible", !vet.estaDisponible("2026-12-01", 7));
            vet.setHorario("formato raro");
            verificar("Horario invalido -> no disponible", !vet.estaDisponible("2026-12-01", 9));
            vet.setHorario("08:00-14:00");
        } else {
            verificar("El veterinario existe para probar su disponibilidad", false);
        }

        // ---------- 7. Modificar ----------
        titulo("7. Modificar");
        verificar("Modificar datos del recepcionista",
                gestor.modificar(new Recepcionista("23456789", "Luis Miguel", "Rojas", "lrojas", "nueva1")));
        Empleado modificado = gestor.buscarPorDNI("23456789");
        verificar("El cambio se guardo", modificado != null && modificado.getNombre().equals("Luis Miguel"));
        esperarError(gestor, "Modificar con usuario de OTRO empleado",
                gestor.modificar(new Recepcionista("23456789", "Luis", "Rojas", "admin", "nueva1")));
        esperarError(gestor, "Modificar DNI inexistente",
                gestor.modificar(new Recepcionista("99999999", "Luis", "Rojas", "luis99", "nueva1")));
        esperarError(gestor, "Cambiar rol del unico administrador",
                gestor.modificar(new Recepcionista("12345678", "Admin", "Sistema", "admin", "1234")));

        // ---------- 8. Eliminar ----------
        titulo("8. Eliminar");
        esperarError(gestor, "Eliminar al unico administrador", gestor.eliminar("12345678"));
        verificar("Eliminar al recepcionista", gestor.eliminar("23456789"));
        verificar("Cantidad = 2 y sin huecos",
                gestor.getCantidad() == 2 && gestor.getEmpleado(2) == null
                        && gestor.getEmpleado(1) != null);
        esperarError(gestor, "Eliminar de nuevo (ya no existe)", gestor.eliminar("23456789"));
        verificar("Tras eliminar, el veterinario sigue accesible", gestor.buscarPorDNI("34567890") != null);

        // ---------- 9. Ampliacion del arreglo ----------
        titulo("9. Ampliacion automatica del arreglo (25 empleados mas)");
        boolean todosOk = true;
        for (int i = 0; i < 25; i++) {
            String dni = String.format("%08d", 50000000 + i);
            boolean ok = gestor.registrar(new Recepcionista(dni, "Prueba", "Numero", "user" + i, "1234"));
            if (!ok) todosOk = false;
        }
        verificar("Se registraron los 25", todosOk);
        verificar("Cantidad = 27", gestor.getCantidad() == 27);
        verificar("getEmpleado fuera de rango devuelve null", gestor.getEmpleado(100) == null);

        // ---------- Resumen ----------
        System.out.println("\n===== RESULTADO: " + exitosas + " / " + total + " pruebas correctas =====");
    }

    // ---------- Utilidades de prueba ----------
    private static void titulo(String texto) {
        System.out.println("\n--- " + texto + " ---");
    }

    private static void verificar(String descripcion, boolean condicion) {
        total++;
        if (condicion) exitosas++;
        System.out.println((condicion ? "  [OK]    " : "  [FALLO] ") + descripcion);
    }

    /** La operacion debe haber FUNCIONADO (true). Si falla, muestra la causa. */
    private static void esperarOk(GestorEmpleados gestor, String descripcion, boolean resultado) {
        verificar(descripcion, resultado);
        if (!resultado) System.out.println("            causa: " + gestor.getUltimoError());
    }

    /** Cantidad de opciones de menu del empleado con ese DNI, o -1 si no existe. */
    private static int cantidadOpciones(GestorEmpleados gestor, String dni) {
        Empleado e = gestor.buscarPorDNI(dni);
        return e == null ? -1 : e.getOpcionesMenu().length;
    }

    /** La operacion debe haber FALLADO (false). Muestra el mensaje que vera el usuario. */
    private static void esperarError(GestorEmpleados gestor, String descripcion, boolean resultado) {
        verificar(descripcion + " -> rechazado", !resultado);
        if (!resultado) System.out.println("            mensaje: " + gestor.getUltimoError());
    }
    
    
}
