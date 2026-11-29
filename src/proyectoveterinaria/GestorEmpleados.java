        /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria;

import modelo.Administrador;
import modelo.Empleado;
import utiles.Validador;

/**
 *
 * @author EQUIPO
 */
public class GestorEmpleados {
    private Empleado[] empleados = new Empleado[10];
    private int cantidad = 0;
    private String ultimoError = "";

    // ---------- REGISTRAR ----------
    public boolean registrar(Empleado e) {
        ultimoError = "";

        String error = validarDatos(e);
        if (error != null) return fallar(error);

        if (posicionPorDNI(e.getDNI()) != -1) return fallar("Ya existe un empleado con ese DNI.");
        if (buscarPorUsuario(e.getUsuario()) != null)
            return fallar("El usuario '" + e.getUsuario() + "' ya esta en uso.");

        if (cantidad == empleados.length) ampliarArreglo();
        empleados[cantidad] = e;
        cantidad++;
        return true;
    }

    // ---------- MODIFICAR ----------
    /** Busca al empleado por el DNI de 'e' y reemplaza sus datos (el DNI no se puede cambiar). */
    public boolean modificar(Empleado e) {
        ultimoError = "";

        String error = validarDatos(e);
        if (error != null) return fallar(error);

        int pos = posicionPorDNI(e.getDNI());
        if (pos == -1) return fallar("No se encontro un empleado con ese DNI.");

        Empleado actual = empleados[pos];

        Empleado otroUsuario = buscarPorUsuario(e.getUsuario());
        if (otroUsuario != null && otroUsuario != actual)
            return fallar("El usuario '" + e.getUsuario() + "' ya esta en uso.");

        // No dejar el sistema sin administradores al cambiar el rol
        if (actual instanceof Administrador && !(e instanceof Administrador)
                && contarAdministradores() == 1) {
            return fallar("No se puede cambiar el rol del unico administrador del sistema.");
        }

        empleados[pos] = e;
        return true;
    }

    // ---------- ELIMINAR ----------
    public boolean eliminar(Empleado e) {
        if (e == null) return fallar("El empleado no puede ser nulo.");
        return eliminar(e.getDNI());
    }

    public boolean eliminar(String dni) {
        ultimoError = "";

        int pos = posicionPorDNI(dni);
        if (pos == -1) return fallar("No se encontro un empleado con ese DNI.");

        if (empleados[pos] instanceof Administrador && contarAdministradores() == 1) {
            return fallar("No se puede eliminar al unico administrador del sistema.");
        }

        for (int i = pos; i < cantidad - 1; i++) {
            empleados[i] = empleados[i + 1];   // desplaza a la izquierda
        }
        empleados[cantidad - 1] = null;
        cantidad--;
        return true;
    }

    // ---------- BUSCAR ----------
    public Empleado buscarPorDNI(String dni) {
        int pos = posicionPorDNI(dni);
        return pos == -1 ? null : empleados[pos];
    }

    public Empleado buscarPorUsuario(String usuario) {
        if (usuario == null) return null;
        for (int i = 0; i < cantidad; i++) {
            if (empleados[i].getUsuario().equalsIgnoreCase(usuario.trim())) {
                return empleados[i];
            }
        }
        return null;
    }

    public boolean existeDNI(String dni) {
        return posicionPorDNI(dni) != -1;
    }

    // ---------- AUTENTICAR (RF11) ----------
    /** Devuelve el empleado si las credenciales son correctas, o null si no. */
    public Empleado autenticar(String usuario, String clave) {
        if (usuario == null || clave == null) return null;
        Empleado e = buscarPorUsuario(usuario);
        if (e != null && e.getContraseña().equals(clave)) {
            return e;
        }
        return null;
    }

    // ---------- LISTAR ----------
    /** Copia del arreglo sin posiciones null (util para llenar el JTable). */
    public Empleado[] listar() {
        Empleado[] lista = new Empleado[cantidad];
        for (int i = 0; i < cantidad; i++) {
            lista[i] = empleados[i];
        }
        return lista;
    }

    /** Empleados de un rol (RF05 la usa para obtener veterinarios). */
    public Empleado[] listarPorRol(String rol) {
        int contador = 0;
        for (int i = 0; i < cantidad; i++) {
            if (empleados[i].getRol().equalsIgnoreCase(rol)) contador++;
        }

        Empleado[] resultado = new Empleado[contador];
        int k = 0;
        for (int i = 0; i < cantidad; i++) {
            if (empleados[i].getRol().equalsIgnoreCase(rol)) {
                resultado[k++] = empleados[i];
            }
        }
        return resultado;
    }

    // ---------- GETTERS ----------
    public int getCantidad() { return cantidad; }

    public Empleado getEmpleado(int i) {
        if (i < 0 || i >= cantidad) return null;
        return empleados[i];
    }

    /** Mensaje de la ultima operacion que devolvio false. */
    public String getUltimoError() { return ultimoError; }

    // ---------- METODOS PRIVADOS AUXILIARES ----------
    private String validarDatos(Empleado e) {
        if (e == null) return "El empleado no puede ser nulo.";

        String error = Validador.validarEmpleado(e.getDNI(), e.getNombre(),
                e.getApellido(), e.getUsuario(), e.getContraseña());
        if (error != null) return error;

        if (e.getRol() == null || e.getRol().trim().isEmpty()) return "Debe seleccionar un rol.";
        return null;
    }

    private boolean fallar(String mensaje) {
        ultimoError = mensaje;
        return false;
    }

    private int posicionPorDNI(String dni) {
        if (dni == null) return -1;
        for (int i = 0; i < cantidad; i++) {
            if (empleados[i].getDNI().equals(dni)) return i;
        }
        return -1;
    }

    private int contarAdministradores() {
        int total = 0;
        for (int i = 0; i < cantidad; i++) {
            if (empleados[i] instanceof Administrador) total++;
        }
        return total;
    }

    private void ampliarArreglo() {
        Empleado[] nuevo = new Empleado[empleados.length * 2];
        for (int i = 0; i < cantidad; i++) {
            nuevo[i] = empleados[i];
        }
        empleados = nuevo;
    }
}
