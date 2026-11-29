/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria;
import modelo.Cliente;
import proyectoveterinaria.RF03.Perro;
import proyectoveterinaria.RF03.Gato;
import proyectoveterinaria.RF03.Ave;
import proyectoveterinaria.RF03.Mascota;
/**
 *
 * @author EQUIPO
 */
public class MainRF03 {
    
    private static int total = 0;
    private static int exitosas = 0;

    private static final String FECHA = "15/03/2020";

    public static void main(String[] args) {
        System.out.println("===== PRUEBAS RF03: GESTION DE MASCOTAS =====");

        // ---------- Preparacion: clientes (propietarios) ----------
        GestorClientes gc = new GestorClientes();
        Cliente c1 = new Cliente("11111111", "Maria", "Lopez", "987654321", "maria@mail.com", "Av. Lima 123");
        Cliente c2 = new Cliente("22222222", "Jose", "Perez", "955444333", "jose@mail.com", "Jr. Cusco 5");
        Cliente noRegistrado = new Cliente("99999999", "Fantasma", "Cliente", "911222333", "f@mail.com", "Calle 1");

        if (!gc.registrar(c1) || !gc.registrar(c2)) {
            System.out.println("No se pudieron registrar los clientes de prueba: " + gc.getUltimoError());
            System.out.println("Revisa GestorClientes y el constructor de Cliente. Prueba detenida.");
            return;
        }
        GestorMascotas gm = new GestorMascotas(gc);

        // ---------- 1. Registro valido ----------
        titulo("1. Registro de mascotas validas (Perro, Gato, Ave)");
        esperarOk(gm, "Registrar Perro", gm.registrar(new Perro("P001", "Rex", "Labrador", "Macho", FECHA, 25.0, "Activo", c1)));
        esperarOk(gm, "Registrar Gato", gm.registrar(new Gato("G001", "Michi", "Siames", "Hembra", FECHA, 4.0, "Activo", c1)));
        esperarOk(gm, "Registrar Ave", gm.registrar(new Ave("A001", "Pepe", "Loro", "Macho", FECHA, 0.4, "Activo", c2)));
        verificar("Cantidad = 3", gm.getCantidad() == 3);
        verificar("El Perro tiene especie 'Perro'", gm.buscarPorCodigo("P001").getEspecie().equals("Perro"));
        verificar("El Gato tiene especie 'Gato'", gm.buscarPorCodigo("G001").getEspecie().equals("Gato"));
        verificar("El Ave tiene especie 'Ave'", gm.buscarPorCodigo("A001").getEspecie().equals("Ave"));

        // ---------- 2. Validaciones ----------
        titulo("2. Validaciones (todas deben ser rechazadas)");
        esperarError(gm, "Codigo duplicado",
                gm.registrar(new Perro("P001", "Otro", "Mestizo", "Macho", FECHA, 10, "Activo", c1)));
        esperarError(gm, "Codigo vacio",
                gm.registrar(new Perro("", "Otro", "Mestizo", "Macho", FECHA, 10, "Activo", c1)));
        esperarError(gm, "Nombre vacio",
                gm.registrar(new Perro("P900", " ", "Mestizo", "Macho", FECHA, 10, "Activo", c1)));
        esperarError(gm, "Raza vacia",
                gm.registrar(new Perro("P900", "Otro", "", "Macho", FECHA, 10, "Activo", c1)));
        esperarError(gm, "Sexo invalido",
                gm.registrar(new Perro("P900", "Otro", "Mestizo", "Indefinido", FECHA, 10, "Activo", c1)));
        esperarError(gm, "Fecha con formato incorrecto",
                gm.registrar(new Perro("P900", "Otro", "Mestizo", "Macho", "2020-03-15", 10, "Activo", c1)));
        esperarError(gm, "Fecha inexistente (31/02)",
                gm.registrar(new Perro("P900", "Otro", "Mestizo", "Macho", "31/02/2020", 10, "Activo", c1)));
        esperarError(gm, "Fecha futura",
                gm.registrar(new Perro("P900", "Otro", "Mestizo", "Macho", "01/01/2099", 10, "Activo", c1)));
        esperarError(gm, "Peso cero",
                gm.registrar(new Perro("P900", "Otro", "Mestizo", "Macho", FECHA, 0, "Activo", c1)));
        esperarError(gm, "Peso negativo",
                gm.registrar(new Perro("P900", "Otro", "Mestizo", "Macho", FECHA, -5, "Activo", c1)));
        esperarError(gm, "Estado vacio",
                gm.registrar(new Perro("P900", "Otro", "Mestizo", "Macho", FECHA, 10, "", c1)));
        esperarError(gm, "Sin propietario",
                gm.registrar(new Perro("P900", "Otro", "Mestizo", "Macho", FECHA, 10, "Activo", null)));
        esperarError(gm, "Propietario no registrado como cliente",
                gm.registrar(new Perro("P900", "Otro", "Mestizo", "Macho", FECHA, 10, "Activo", noRegistrado)));
        esperarError(gm, "Mascota nula", gm.registrar(null));
        verificar("Cantidad sigue en 3", gm.getCantidad() == 3);

        // ---------- 3. Buscar ----------
        titulo("3. Buscar");
        verificar("Buscar por codigo existente", gm.buscarPorCodigo("P001") != null);
        verificar("Buscar sin distinguir mayusculas", gm.buscarPorCodigo("p001") != null);
        verificar("Buscar codigo inexistente devuelve null", gm.buscarPorCodigo("ZZZ") == null);
        verificar("Buscar con null devuelve null", gm.buscarPorCodigo(null) == null);
        verificar("existeCodigo true", gm.existeCodigo("G001"));
        verificar("existeCodigo false", !gm.existeCodigo("NOEXISTE"));

        // ---------- 4. Por propietario ----------
        titulo("4. Mascotas por propietario");
        verificar("Maria tiene 2 mascotas", gm.listarPorPropietario("11111111").length == 2);
        verificar("Jose tiene 1 mascota", gm.listarPorPropietario("22222222").length == 1);
        verificar("DNI sin mascotas devuelve arreglo vacio", gm.listarPorPropietario("00000000").length == 0);

        // ---------- 5. Codigo automatico ----------
        titulo("5. Generacion de codigo");
        String codigo1 = gm.generarCodigo();
        verificar("Primer codigo generado es M0001", codigo1.equals("M0001"));
        esperarOk(gm, "Registrar mascota con el codigo generado",
                gm.registrar(new Perro(codigo1, "Toby", "Beagle", "Macho", FECHA, 12.0, "Activo", c2)));
        esperarOk(gm, "Registrar mascota con codigo manual M0002",
                gm.registrar(new Gato("M0002", "Luna", "Persa", "Hembra", FECHA, 3.5, "Activo", c2)));
        String codigo3 = gm.generarCodigo();
        verificar("El siguiente codigo salta el M0002 ya usado (M0003)", codigo3.equals("M0003"));
        verificar("Cantidad = 5", gm.getCantidad() == 5);

        // ---------- 6. Polimorfismo ----------
        titulo("6. Polimorfismo (cada objeto es de su tipo concreto)");
        Mascota[] todas = gm.listar();
        for (int i = 0; i < todas.length; i++) {
            System.out.println("   " + todas[i].getCodigoMascota() + " | " + todas[i].getNombre()
                    + " | clase: " + todas[i].getClass().getSimpleName()
                    + " | propietario: " + todas[i].getPropietario().getNombre());
        }
        verificar("listar() devuelve 5 sin nulos", todas.length == 5 && sinNulos(todas));
        /*
         * Cuando calcularDosis este implementado y Medicamento tenga su dato de dosis,
         * descomenta esto (ajusta el constructor de Medicamento a tu clase):
         *
         * Medicamento med = new Medicamento(...);
         * for (int i = 0; i < todas.length; i++) {
         *     System.out.println("   " + todas[i].getNombre() + " -> dosis: " + todas[i].calcularDosis(med));
         * }
         */

        // ---------- 7. Modificar ----------
        titulo("7. Modificar");
        esperarOk(gm, "Modificar el gato G001",
                gm.modificar(new Gato("G001", "Michi Grande", "Siames", "Hembra", FECHA, 4.5, "En tratamiento", c1)));
        Mascota g = gm.buscarPorCodigo("G001");
        verificar("El nombre cambio", g != null && g.getNombre().equals("Michi Grande"));
        verificar("El peso cambio", g != null && g.getPeso() == 4.5);
        verificar("El estado cambio", g != null && g.getEstado().equals("En tratamiento"));
        esperarOk(gm, "Modificar intentando cambiar propietario y tipo",
                gm.modificar(new Perro("G001", "Michi Grande", "Siames", "Hembra", FECHA, 4.5, "Activo", c2)));
        g = gm.buscarPorCodigo("G001");
        verificar("El propietario NO cambia", g != null && g.getPropietario().getDNI().equals("11111111"));
        verificar("El tipo NO cambia (sigue siendo Gato)", g != null && g.getEspecie().equals("Gato"));
        esperarError(gm, "Modificar codigo inexistente",
                gm.modificar(new Perro("NOEXISTE", "Rex", "Labrador", "Macho", FECHA, 20, "Activo", c1)));
        esperarError(gm, "Modificar con peso invalido",
                gm.modificar(new Perro("P001", "Rex", "Labrador", "Macho", FECHA, -1, "Activo", c1)));
        verificar("El peso de Rex no se altero por el intento invalido", gm.buscarPorCodigo("P001").getPeso() == 25.0);

        // ---------- 8. Eliminar ----------
        titulo("8. Eliminar");
        esperarOk(gm, "Eliminar por objeto (Rex)", gm.eliminar(gm.buscarPorCodigo("P001")));
        esperarOk(gm, "Eliminar por codigo (G001)", gm.eliminar("G001"));
        verificar("Cantidad = 3", gm.getCantidad() == 3);
        verificar("Sin huecos en el arreglo", gm.listar().length == 3 && sinNulos(gm.listar()));
        esperarError(gm, "Eliminar codigo inexistente", gm.eliminar("P001"));
        esperarError(gm, "Eliminar mascota nula", gm.eliminar((Mascota) null));

        // ---------- 9. Ampliacion del arreglo ----------
        titulo("9. Ampliacion automatica del arreglo (25 mascotas mas)");
        boolean todosOk = true;
        for (int i = 0; i < 25; i++) {
            String cod = "X" + (1000 + i);   // X1000, X1001, ...
            if (!gm.registrar(new Perro(cod, "Prueba" + i, "Mestizo", "Macho", FECHA, 10.0, "Activo", c1))) {
                todosOk = false;
            }
        }
        verificar("Se registraron las 25", todosOk);
        verificar("Cantidad = 28", gm.getCantidad() == 28);
        verificar("Maria tiene 25 mascotas", gm.listarPorPropietario("11111111").length == 25);

        System.out.println("\n===== RESULTADO: " + exitosas + " / " + total + " pruebas correctas =====");
    }

    // ---------- Utilidades de prueba ----------
    private static boolean sinNulos(Mascota[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == null) return false;
        }
        return true;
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
    private static void esperarOk(GestorMascotas gm, String descripcion, boolean resultado) {
        verificar(descripcion, resultado);
        if (!resultado) System.out.println("            causa: " + gm.getUltimoError());
    }

    /** La operacion debe haber FALLADO (false). Muestra el mensaje que vera el usuario. */
    private static void esperarError(GestorMascotas gm, String descripcion, boolean resultado) {
        verificar(descripcion + " -> rechazado", !resultado);
        if (!resultado) System.out.println("            mensaje: " + gm.getUltimoError());
    }
    
}
