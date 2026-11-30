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
public class ClinicaVeterinaria {
     /** Credenciales del administrador que existe al iniciar (cambiar la clave desde Gestionar empleados). */
    public static final String USUARIO_ADMIN_INICIAL = "admin";
    public static final String CLAVE_ADMIN_INICIAL = "admin123";

    private final GestorEmpleados gestorEmpleados;
    private final GestorClientes gestorClientes;
    private final GestorMascotas gestorMascotas;
    private final GestorServicios gestorServicios;
    private final GestorMedicamentos gestorMedicamentos;
    private final GestorCitas gestorCitas;
    private final GestorComprobantes gestorComprobantes;

    private Empleado empleadoActual;   // null = nadie ha iniciado sesion
    private String ultimoError = "";

    public ClinicaVeterinaria() {
        // Los gestores se crean en este orden porque unos dependen de otros
        gestorEmpleados = new GestorEmpleados();
        gestorClientes = new GestorClientes();
        gestorMascotas = new GestorMascotas(gestorClientes);
        gestorServicios = new GestorServicios();
        gestorMedicamentos = new GestorMedicamentos();
        gestorCitas = new GestorCitas(gestorMascotas, gestorEmpleados);
        gestorComprobantes = new GestorComprobantes();

        // Datos iniciales: sin un administrador nadie podria entrar al sistema
        gestorEmpleados.registrar(new Administrador("00000001", "Administrador", "Sistema",
                USUARIO_ADMIN_INICIAL, CLAVE_ADMIN_INICIAL));
        gestorServicios.cargarPredeterminados();
    }

    // ---------- AUTENTICACION ----------

    /**
     * Inicia sesion. Devuelve el empleado autenticado, o null si falla
     * (el motivo queda en getUltimoError()). Si falla, la sesion actual no cambia.
     * El mensaje no revela si lo incorrecto fue el usuario o la contrasena.
     */
    public Empleado login(String usuario, String clave) {
        ultimoError = "";

        if (Validador.esVacio(usuario)) {
            ultimoError = "Ingrese su usuario.";
            return null;
        }
        if (clave == null || clave.isEmpty()) {
            ultimoError = "Ingrese su contrasena.";
            return null;
        }

        Empleado e = gestorEmpleados.autenticar(usuario.trim(), clave);
        if (e == null) {
            ultimoError = "Usuario o contrasena incorrectos.";
            return null;
        }

        empleadoActual = e;
        return e;
    }

    public void logout() {
        empleadoActual = null;
    }

    public boolean estaLogueado() {
        return empleadoActual != null;
    }

    public Empleado getEmpleadoActual() {
        return empleadoActual;
    }

    // ---------- CONTROL DE ACCESO POR ROL ----------

    /** Opciones de menu del empleado autenticado (arreglo vacio si nadie inicio sesion). */
    public String[] getOpcionesMenuActual() {
        if (empleadoActual == null) return new String[0];
        return empleadoActual.getOpcionesMenu();
    }

    /** true si el rol del empleado autenticado incluye esa opcion (usar las constantes Empleado.OPCION_...). */
    public boolean puedeAcceder(String opcion) {
        if (empleadoActual == null || opcion == null) return false;
        String[] opciones = empleadoActual.getOpcionesMenu();
        for (int i = 0; i < opciones.length; i++) {
            if (opciones[i].equals(opcion)) return true;
        }
        return false;
    }

    /** Devuelve el motivo si NO se puede acceder a la opcion, o null si se puede. */
    public String validarAcceso(String opcion) {
        if (empleadoActual == null) return "Debe iniciar sesion.";
        if (!puedeAcceder(opcion)) {
            return "Su rol (" + empleadoActual.getRol() + ") no tiene acceso a: " + opcion + ".";
        }
        return null;
    }

    public String getUltimoError() {
        return ultimoError;
    }

    // ---------- GESTORES (los usan los formularios) ----------
    public GestorEmpleados getGestorEmpleados() { return gestorEmpleados; }
    public GestorClientes getGestorClientes() { return gestorClientes; }
    public GestorMascotas getGestorMascotas() { return gestorMascotas; }
    public GestorServicios getGestorServicios() { return gestorServicios; }
    public GestorMedicamentos getGestorMedicamentos() { return gestorMedicamentos; }
    public GestorCitas getGestorCitas() { return gestorCitas; }
    public GestorComprobantes getGestorComprobantes() { return gestorComprobantes; }
    
}
