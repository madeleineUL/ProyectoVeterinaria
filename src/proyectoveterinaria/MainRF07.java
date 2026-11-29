/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import proyectoveterinaria.RF03.Ave;
import modelo.Cliente;
import proyectoveterinaria.RF03.Gato;
import proyectoveterinaria.RF03.Mascota;
import proyectoveterinaria.RF03.Medicamento;
import proyectoveterinaria.RF03.Perro;
import utiles.Fechas;

/**
 *
 * @author EQUIPO
 */
public class MainRF07 {
     private static int total = 0;
    private static int exitosas = 0;

    private static final String FUTURA = "31/12/2030";

    public static void main(String[] args) {
        System.out.println("===== PRUEBAS RF07: MEDICAMENTOS E INVENTARIO =====");

        GestorMedicamentos g = new GestorMedicamentos();

        // ---------- 1. Registro valido ----------
        titulo("1. Registro valido");
        esperarOk(g, "Registrar Amoxicilina",
                g.registrar(new Medicamento("MED001", "Amoxicilina", 10, 12.5, FUTURA, 10.0)));
        esperarOk(g, "Registrar Ibuprofeno",
                g.registrar(new Medicamento("MED002", "Ibuprofeno", 5, 8.0, FUTURA, 5.0)));
        verificar("Cantidad = 2", g.getCantidad() == 2);

        // ---------- 2. Validaciones ----------
        titulo("2. Validaciones (todas deben ser rechazadas)");
        esperarError(g, "Codigo duplicado",
                g.registrar(new Medicamento("MED001", "Otro", 1, 1.0, FUTURA, 1.0)));
        esperarError(g, "Codigo duplicado con otras mayusculas",
                g.registrar(new Medicamento("med001", "Otro", 1, 1.0, FUTURA, 1.0)));
        esperarError(g, "Codigo vacio", g.registrar(new Medicamento("", "Otro", 1, 1.0, FUTURA, 1.0)));
        esperarError(g, "Nombre vacio", g.registrar(new Medicamento("MED900", "  ", 1, 1.0, FUTURA, 1.0)));
        esperarError(g, "Stock negativo", g.registrar(new Medicamento("MED900", "Otro", -1, 1.0, FUTURA, 1.0)));
        esperarError(g, "Precio cero", g.registrar(new Medicamento("MED900", "Otro", 1, 0, FUTURA, 1.0)));
        esperarError(g, "Precio negativo", g.registrar(new Medicamento("MED900", "Otro", 1, -3.0, FUTURA, 1.0)));
        esperarError(g, "Fecha con formato incorrecto",
                g.registrar(new Medicamento("MED900", "Otro", 1, 1.0, "2030-12-31", 1.0)));
        esperarError(g, "Fecha inexistente (31/02)",
                g.registrar(new Medicamento("MED900", "Otro", 1, 1.0, "31/02/2030", 1.0)));
        esperarError(g, "Dosis por kilo cero", g.registrar(new Medicamento("MED900", "Otro", 1, 1.0, FUTURA, 0)));
        esperarError(g, "Medicamento nulo", g.registrar(null));
        verificar("Cantidad sigue en 2", g.getCantidad() == 2);

        titulo("2.1 Casos que SI se aceptan (inventario real)");
        esperarOk(g, "Registrar un medicamento ya vencido (se acepta, pero no se podra usar)",
                g.registrar(new Medicamento("MED003", "Suero vencido", 10, 5.0, "01/01/2020", 5.0)));
        esperarOk(g, "Registrar un medicamento sin stock (agotado)",
                g.registrar(new Medicamento("MED004", "Agotado", 0, 9.0, FUTURA, 2.0)));
        verificar("Cantidad = 4", g.getCantidad() == 4);

        // ---------- 3. Vencimiento ----------
        titulo("3. Vencimiento");
        String ayer = LocalDate.now().minusDays(1).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        verificar("Fecha futura: no esta vencido", !g.buscarPorCodigo("MED001").estaVencido());
        verificar("Fecha pasada (2020): esta vencido", g.buscarPorCodigo("MED003").estaVencido());
        verificar("Vence hoy: todavia no esta vencido",
                !new Medicamento("T1", "Hoy", 1, 1.0, Fechas.hoy(), 1.0).estaVencido());
        verificar("Vencio ayer: esta vencido",
                new Medicamento("T2", "Ayer", 1, 1.0, ayer, 1.0).estaVencido());
        verificar("Fecha con formato invalido se trata como vencido",
                new Medicamento("T3", "Raro", 1, 1.0, "abc", 1.0).estaVencido());
        verificar("Fecha nula se trata como vencido",
                new Medicamento("T4", "Nulo", 1, 1.0, null, 1.0).estaVencido());

        // ---------- 4. Stock en el propio medicamento ----------
        titulo("4. Stock (Medicamento)");
        Medicamento m = new Medicamento("T5", "Prueba", 10, 1.0, FUTURA, 1.0);
        verificar("hayStock(3) con stock 10", m.hayStock(3));
        verificar("hayStock(10) exacto", m.hayStock(10));
        verificar("hayStock(11) no alcanza", !m.hayStock(11));
        verificar("hayStock(0) no es valido", !m.hayStock(0));
        verificar("hayStock(-1) no es valido", !m.hayStock(-1));
        verificar("descontarStock(11) falla", !m.descontarStock(11));
        verificar("... y el stock no cambia (10)", m.getStock() == 10);
        verificar("descontarStock(4) funciona", m.descontarStock(4));
        verificar("... stock = 6", m.getStock() == 6);
        verificar("descontarStock(6) deja el stock en 0", m.descontarStock(6) && m.getStock() == 0);
        verificar("descontarStock(1) sin stock falla", !m.descontarStock(1));
        verificar("agregarStock(0) falla", !m.agregarStock(0));
        verificar("agregarStock(-5) falla", !m.agregarStock(-5));
        verificar("agregarStock(7) funciona y el stock = 7", m.agregarStock(7) && m.getStock() == 7);

        // ---------- 5. validarUso ----------
        titulo("5. validarUso (mensajes de RF07)");
        verificar("Con stock y vigente devuelve null", m.validarUso(3) == null);
        mostrar(m.validarUso(0));
        verificar("Cantidad 0 devuelve mensaje", m.validarUso(0) != null);
        mostrar(m.validarUso(8));
        verificar("Stock insuficiente devuelve mensaje", m.validarUso(8) != null);
        mostrar(g.buscarPorCodigo("MED003").validarUso(1));
        verificar("Vencido devuelve mensaje", g.buscarPorCodigo("MED003").validarUso(1) != null);

        // ---------- 6. Inventario desde el gestor ----------
        titulo("6. Inventario desde el gestor");
        Medicamento amox = g.buscarPorCodigo("MED001");
        esperarOk(g, "Reponer 5 unidades de MED001", g.reponerStock("MED001", 5));
        verificar("Stock = 15", amox.getStock() == 15);
        esperarError(g, "Reponer en un codigo inexistente", g.reponerStock("NOEXISTE", 5));
        esperarError(g, "Reponer 0 unidades", g.reponerStock("MED001", 0));
        esperarError(g, "Reponer cantidad negativa", g.reponerStock("MED001", -2));

        esperarOk(g, "puedeUsar 3 unidades de MED001", g.puedeUsar("MED001", 3));
        esperarError(g, "puedeUsar 100 unidades (no alcanza)", g.puedeUsar("MED001", 100));
        esperarError(g, "puedeUsar un medicamento vencido", g.puedeUsar("MED003", 1));
        esperarError(g, "puedeUsar un codigo inexistente", g.puedeUsar("NOEXISTE", 1));
        esperarError(g, "puedeUsar cantidad 0", g.puedeUsar("MED001", 0));
        verificar("puedeUsar no descuenta nada (stock sigue en 15)", amox.getStock() == 15);

        esperarOk(g, "Descontar 4 unidades (descuento automatico)", g.descontarStock("MED001", 4));
        verificar("Stock = 11", amox.getStock() == 11);
        esperarError(g, "Descontar mas de lo disponible", g.descontarStock("MED001", 100));
        verificar("El rechazo no cambio el stock (11)", amox.getStock() == 11);
        esperarError(g, "Descontar un medicamento vencido", g.descontarStock("MED003", 1));
        verificar("El vencido conserva su stock (10)", g.buscarPorCodigo("MED003").getStock() == 10);
        esperarError(g, "Descontar un medicamento agotado", g.descontarStock("MED004", 1));

        // ---------- 7. Modificar ----------
        titulo("7. Modificar");
        esperarOk(g, "Modificar nombre, precio, vencimiento y dosis de MED002",
                g.modificar(new Medicamento("MED002", "Ibuprofeno forte", 999, 9.5, "31/12/2031", 6.0)));
        Medicamento ibu = g.buscarPorCodigo("MED002");
        verificar("El nombre cambio", ibu.getNombre().equals("Ibuprofeno forte"));
        verificar("El precio cambio", iguales(ibu.getPrecioUnitario(), 9.5));
        verificar("El vencimiento cambio", ibu.getFechaVencimiento().equals("31/12/2031"));
        verificar("La dosis por kilo cambio", iguales(ibu.getDosisPorKg(), 6.0));
        verificar("El stock NO se modifica con 'modificar' (sigue en 5)", ibu.getStock() == 5);
        esperarError(g, "Modificar un codigo inexistente",
                g.modificar(new Medicamento("NOEXISTE", "Algo", 1, 1.0, FUTURA, 1.0)));
        esperarError(g, "Modificar con precio invalido",
                g.modificar(new Medicamento("MED002", "Ibuprofeno forte", 5, -1.0, FUTURA, 6.0)));
        verificar("El precio no se altero por el intento invalido", iguales(ibu.getPrecioUnitario(), 9.5));

        // ---------- 8. Disponibles ----------
        titulo("8. listarDisponibles (no vencidos y con stock)");
        Medicamento[] disponibles = g.listarDisponibles();
        verificar("Hay 2 disponibles (MED001 y MED002)", disponibles.length == 2);
        verificar("El vencido y el agotado no aparecen",
                !contiene(disponibles, "MED003") && !contiene(disponibles, "MED004"));
        verificar("listar() devuelve los 4", g.listar().length == 4);

        // ---------- 9. Eliminar ----------
        titulo("9. Eliminar");
        esperarOk(g, "Eliminar por objeto (MED004)", g.eliminar(g.buscarPorCodigo("MED004")));
        esperarOk(g, "Eliminar por codigo (MED003)", g.eliminar("MED003"));
        verificar("Cantidad = 2", g.getCantidad() == 2);
        verificar("Sin huecos", g.listar().length == 2 && g.getMedicamento(0) != null
                && g.getMedicamento(1) != null && g.getMedicamento(2) == null);
        esperarError(g, "Eliminar un codigo que ya no existe", g.eliminar("MED003"));
        esperarError(g, "Eliminar medicamento nulo", g.eliminar((Medicamento) null));

        // ---------- 10. Ampliacion ----------
        titulo("10. Ampliacion automatica del arreglo (25 medicamentos mas)");
        boolean todosOk = true;
        for (int i = 0; i < 25; i++) {
            String cod = "X" + (1000 + i);
            if (!g.registrar(new Medicamento(cod, "Medicamento " + i, 1, 1.0 + i, FUTURA, 1.0))) todosOk = false;
        }
        verificar("Se registraron los 25", todosOk);
        verificar("Cantidad = 27", g.getCantidad() == 27);
        verificar("getMedicamento fuera de rango devuelve null", g.getMedicamento(100) == null);

        // ---------- 11. Dosis sugerida (RF03) ----------
        titulo("11. Dosis sugerida por especie (dosis base = 10 mg/kg)");
        Cliente dueno = new Cliente("11111111", "Maria", "Lopez", "987654321", "maria@mail.com", "Av. Lima 123");
        Medicamento base = new Medicamento("D1", "Dosis base", 1, 1.0, FUTURA, 10.0);
        Mascota rex = new Perro("P001", "Rex", "Labrador", "Macho", "15/03/2020", 25.0, "Activo", dueno);
        Mascota michi = new Gato("G001", "Michi", "Siames", "Hembra", "15/03/2020", 4.0, "Activo", dueno);
        Mascota pepe = new Ave("A001", "Pepe", "Loro", "Macho", "15/03/2020", 0.4, "Activo", dueno);
        Mascota[] todas = { rex, michi, pepe };
        for (int i = 0; i < todas.length; i++) {
            System.out.println("   " + todas[i].getNombre() + " (" + todas[i].getEspecie() + ", "
                    + todas[i].getPeso() + " kg) -> " + todas[i].calcularDosis(base) + " mg");
        }
        verificar("Perro 25 kg: 25 x 10 x 1.0 = 250 mg", iguales(rex.calcularDosis(base), 250.0));
        verificar("Gato 4 kg: 4 x 10 x 0.8 = 32 mg", iguales(michi.calcularDosis(base), 32.0));
        verificar("Ave 0.4 kg: 0.4 x 10 x 0.2 = 0.8 mg", iguales(pepe.calcularDosis(base), 0.8));
        verificar("Cada especie calcula distinto con el mismo peso y medicamento",
                !iguales(new Perro("P2", "A", "B", "Macho", "15/03/2020", 5.0, "Activo", dueno).calcularDosis(base),
                         new Gato("G2", "A", "B", "Macho", "15/03/2020", 5.0, "Activo", dueno).calcularDosis(base)));
        verificar("Con medicamento nulo la dosis es 0", iguales(rex.calcularDosis(null), 0.0));

        System.out.println("\n===== RESULTADO: " + exitosas + " / " + total + " pruebas correctas =====");
    }

    // ---------- Utilidades de prueba ----------
    /** Compara decimales con tolerancia, para evitar errores de redondeo. */
    private static boolean iguales(double a, double b) {
        return Math.abs(a - b) < 0.0001;
    }

    private static boolean contiene(Medicamento[] lista, String codigo) {
        for (int i = 0; i < lista.length; i++) {
            if (lista[i].getCodigo().equals(codigo)) return true;
        }
        return false;
    }

    private static void mostrar(String mensaje) {
        System.out.println("            mensaje: " + mensaje);
    }

    private static void titulo(String texto) {
        System.out.println("\n--- " + texto + " ---");
    }

    private static void verificar(String descripcion, boolean condicion) {
        total++;
        if (condicion) exitosas++;
        System.out.println((condicion ? "  [OK]    " : "  [FALLO] ") + descripcion);
    }

    /** La operacion debe haber FUNCIONADO (true). Si falla, muestra la causa. */
    private static void esperarOk(GestorMedicamentos g, String descripcion, boolean resultado) {
        verificar(descripcion, resultado);
        if (!resultado) System.out.println("            causa: " + g.getUltimoError());
    }

    /** La operacion debe haber sido RECHAZADA (false). Muestra el mensaje que vera el usuario. */
    private static void esperarError(GestorMedicamentos g, String descripcion, boolean resultado) {
        verificar(descripcion + " -> rechazada", !resultado);
        if (!resultado) System.out.println("            mensaje: " + g.getUltimoError());
    }
    
}
