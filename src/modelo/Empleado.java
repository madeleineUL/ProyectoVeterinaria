/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author EQUIPO
 */
public abstract class Empleado extends Persona {
    protected String usuario;
    protected String contraseña;
    protected String rol;
    
    public static final String rolAdministrador = "Administrador";
    public static final String rolRecepcion = "Recepcionista";
    public static final String rolVeterinario = "Veterinario";
    
     public static final String opcionEmpleados = "Gestionar empleados";
    public static final String opcionServicios = "Gestionar servicios";
    public static final String opcionMedicamentos = "Gestionar medicamentos";
    public static final String opcionReportes = "Reportes";
    public static final String opcionClientes = "Gestionar clientes";
    public static final String opcionMascotas = "Gestionar mascotas";
    public static final String opcionCitas = "Programar citas";
    public static final String opcionDiagnosticos = "Registrar diagnosticos";
    public static final String opcionTratamientos = "Registrar tratamientos";
    public static final String opcionFinalizar = "Finalizar atenciones";
    

    public Empleado(String DNI, String nombre, String apellido,
                    String usuario, String contraseña) {
        super(DNI, nombre, apellido);
        this.usuario = usuario;
        this.contraseña = contraseña;
    }    

    public String getDNI(){
        return DNI;
    }


    public String getUsuario() {
        return usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    
    
    public abstract String getRol();
    public abstract String[] getOpcionesMenu();
    
    @Override
    public String toString() {
        return getDNI() + " - " + getNombre() + " " + getApellido() + " (" + getRol() + ")";
    }
    
    
    
    
}
