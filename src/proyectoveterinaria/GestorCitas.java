/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria;
import proyectovteterinaria.RF05.Cita;
import modelo.Veterinario;
import modelo.Empleado;
import proyectoveterinaria.RF03.Mascota;
/**
 *
 * @author danie
 */
public class GestorCitas {
    private Cita[] citas = new Cita[10];
    private int cantidad = 0;
    private int correlativo = 0;
    private int horaApertura = 8;
    private int horaCierre = 18;
    private GestorMascotas gestorMascotas;
    private GestorEmpleados gestorEmpleados;
    
    public GestorCitas(GestorMascotas gestorMascotas,GestorEmpleados gestorEmpleados) {
    this.gestorMascotas = gestorMascotas;
    this.gestorEmpleados = gestorEmpleados;
}
    
    
public String registrar(Cita cita) {

    if (cita == null) {
        return "Error: la cita no puede estar vacía.";
    }

    if (cantidad == citas.length) {
        return "Error: no hay espacio para registrar más citas.";
    }

    if (cita.getMascota() == null
            || cita.getVeterinario() == null
            || cita.getServicioSolicitado() == null
            || cita.getFecha() == null
            || cita.getFecha().trim().isEmpty()) {
        return "Error: faltan datos obligatorios de la cita.";
    }

    if (gestorMascotas == null
            || gestorMascotas.buscarPorCodigo(
                    cita.getMascota().getCodigoMascota()) == null) {
        return "Error: la mascota no está registrada.";
    }

    if (gestorEmpleados == null) {
        return "Error: no se ha inicializado el gestor de empleados.";
    }

    Empleado empleado = gestorEmpleados.buscarPorDNI(
            cita.getVeterinario().getDNI());

    if (empleado == null || !(empleado instanceof Veterinario)) {
        return "Error: el veterinario no está registrado como empleado.";
    }

    int inicio = cita.getInicioEnMinutos();
    int fin = cita.getFinEnMinutos();

    if (inicio == -1 || fin == -1
            || inicio < horaApertura * 60
            || fin > horaCierre * 60) {
        return "Error: la cita está fuera del horario de atención.";
    }

    for (int i = 0; i < cantidad; i++) {

        if (citas[i].getVeterinario().getDNI().equals(
                cita.getVeterinario().getDNI())
                && cita.seCruzaEnHorario(citas[i])) {

            return "Error: el veterinario ya tiene una cita en ese horario.";
        }
    }

    correlativo++;

    Cita nueva = new Cita(
            correlativo,
            cita.getMascota(),
            cita.getVeterinario(),
            cita.getFecha(),
            cita.getHora(),
            cita.getServicioSolicitado()
    );

    citas[cantidad] = nueva;
    cantidad++;

    return "Cita registrada correctamente. Número: " + correlativo;
}

 
public Cita buscarPorNum(int num) {

    for (int i = 0; i < cantidad; i++) {

        if (citas[i].getNumCorrelativo() == num) {
            return citas[i];
        }
    }

    return null;
}  

public Cita[] listarPorVeterinario(String dni) {

    if (dni == null) {
        return new Cita[0];
    }

    int contador = 0;
    
    for (int i = 0; i < cantidad; i++) {

        if (citas[i].getVeterinario() != null
                && citas[i].getVeterinario().getDNI().equals(dni)) {
            contador++;
        }
    }

    Cita[] resultado = new Cita[contador];

    int posicion = 0;

    for (int i = 0; i < cantidad; i++) {

        if (citas[i].getVeterinario() != null
                && citas[i].getVeterinario().getDNI().equals(dni)) {

            resultado[posicion] = citas[i];
            posicion++;
        }
    }

    return resultado;
}    

public boolean eliminar(Cita cita) {

    if (cita == null) {
        return false;
    }

    for (int i = 0; i < cantidad; i++) {

        if (citas[i].getNumCorrelativo() == cita.getNumCorrelativo()) {

            // Desplazar las citas posteriores una posición
            for (int j = i; j < cantidad - 1; j++) {
                citas[j] = citas[j + 1];
            }

            // Limpiar la última posición ocupada
            citas[cantidad - 1] = null;
            cantidad--;

            return true;
        }
    }

    return false;
}

public Cita[] listar() {

    Cita[] resultado = new Cita[cantidad];

    for (int i = 0; i < cantidad; i++) {
        resultado[i] = citas[i];
    }

    return resultado;
}
    
}
