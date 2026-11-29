/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria;

import modelo.Cliente;

/**
 *
 * @author EQUIPO
 */
public class MainRF02 {
    private static int total = 0;
    private static int exitosas = 0;

    public static void main(String[] args) {
        GestorClientes gestor = new GestorClientes();

        System.out.println("===== PRUEBAS RF02: GESTION DE CLIENTES =====");

        titulo("1. Registro valido");
        verificar("Registrar cliente 1", gestor.registrar(cliente("11111111", "Maria", "Lopez")));
        verificar("Registrar cliente 2", gestor.registrar(cliente("22222222", "Jose", "Perez")));
        verificar("Cantidad = 2", gestor.getCantidad() == 2);

        titulo("2. Validaciones (todas deben ser rechazadas)");
        esperarError(gestor, "DNI duplicado", gestor.registrar(cliente("11111111", "Otra", "Persona")));
        esperarError(gestor, "DNI invalido",
                gestor.registrar(cliente("123", "Otra", "Persona")));
        esperarError(gestor, "Nombre vacio",
                gestor.registrar(cliente("33333333", "", "Persona")));
        esperarError(gestor, "Telefono invalido",
                gestor.registrar(new Cliente("33333333", "Otra", "Persona", "12", "a@b.com", "Av. Lima 1")));
        esperarError(gestor, "Correo invalido",
                gestor.registrar(new Cliente("33333333", "Otra", "Persona", "987654321", "sin-arroba", "Av. Lima 1")));
        esperarError(gestor, "Direccion vacia",
                gestor.registrar(new Cliente("33333333", "Otra", "Persona", "987654321", "a@b.com", " ")));
        esperarError(gestor, "Cliente nulo", gestor.registrar(null));
        verificar("Cantidad sigue en 2", gestor.getCantidad() == 2);

        titulo("3. Buscar");
        verificar("Buscar por DNI existente", gestor.buscarPorDNI("11111111") != null);
        verificar("Buscar por DNI inexistente devuelve null", gestor.buscarPorDNI("99999999") == null);
        verificar("existeDNI true", gestor.existeDNI("22222222"));
        verificar("existeDNI false", !gestor.existeDNI("00000000"));

        titulo("4. Modificar");
        verificar("Modificar cliente 1",
                gestor.modificar(new Cliente("11111111", "Maria Elena", "Lopez", "999888777", "maria@mail.com", "Jr. Cusco 5")));
        verificar("El cambio se guardo", gestor.buscarPorDNI("11111111").getNombre().equals("Maria Elena"));
        esperarError(gestor, "Modificar DNI inexistente",
                gestor.modificar(cliente("99999999", "Nadie", "Nadie")));
        esperarError(gestor, "Modificar con datos invalidos",
                gestor.modificar(new Cliente("11111111", "Maria", "Lopez", "999888777", "malcorreo", "Jr. Cusco 5")));

        titulo("4.1 Modificar conserva el historial (RF09)");
        Cliente frecuente = gestor.buscarPorDNI("22222222");
        for (int i = 0; i < 5; i++) frecuente.registrarAtencionFinalizada();
        verificar("Con 5 atenciones es Cliente Frecuente", frecuente.esFrecuente());
        verificar("Descuento frecuente sobre 100 = 10.0", frecuente.calcularDescuento(100) == 10.0);
        verificar("Cliente regular no recibe descuento",
                gestor.buscarPorDNI("11111111").calcularDescuento(100) == 0.0);
        verificar("Modificar cliente frecuente",
                gestor.modificar(new Cliente("22222222", "Jose Luis", "Perez", "955444333", "jose@mail.com", "Av. Sol 9")));
        verificar("Modificar conserva las atenciones finalizadas",
                gestor.buscarPorDNI("22222222").getAtencionesFinalizadas() == 5);
        verificar("Sigue siendo Cliente Frecuente", gestor.buscarPorDNI("22222222").esFrecuente());
        verificar("Los datos nuevos si se guardaron",
                gestor.buscarPorDNI("22222222").getNombre().equals("Jose Luis"));

        titulo("5. Eliminar");
        Cliente eliminado = gestor.eliminar("11111111");
        verificar("Eliminar devuelve el cliente eliminado", eliminado != null && eliminado.getDNI().equals("11111111"));
        verificar("Cantidad = 1 y sin huecos", gestor.getCantidad() == 1 && gestor.getCliente(0) != null
                && gestor.getCliente(1) == null);
        verificar("Eliminar inexistente devuelve null", gestor.eliminar("11111111") == null);
        System.out.println("            mensaje: " + gestor.getUltimoError());

        titulo("6. Listar y ampliacion (25 clientes mas)");
        boolean todosOk = true;
        for (int i = 0; i < 25; i++) {
            String dni = String.format("%08d", 60000000 + i);
            if (!gestor.registrar(cliente(dni, "Prueba", "Numero"))) todosOk = false;
        }
        verificar("Se registraron los 25", todosOk);
        verificar("listar() devuelve 26 clientes", gestor.listar().length == 26);

        System.out.println("\n===== RESULTADO: " + exitosas + " / " + total + " pruebas correctas =====");
    }

    private static Cliente cliente(String dni, String nombre, String apellido) {
        return new Cliente(dni, nombre, apellido, "987654321", "correo@mail.com", "Av. Lima 123");
    }

    private static void titulo(String texto) {
        System.out.println("\n--- " + texto + " ---");
    }

    private static void verificar(String descripcion, boolean condicion) {
        total++;
        if (condicion) exitosas++;
        System.out.println((condicion ? "  [OK]    " : "  [FALLO] ") + descripcion);
    }

    private static void esperarError(GestorClientes gestor, String descripcion, boolean resultado) {
        verificar(descripcion + " -> rechazado", !resultado);
        if (!resultado) System.out.println("            mensaje: " + gestor.getUltimoError());
    }
    
}
