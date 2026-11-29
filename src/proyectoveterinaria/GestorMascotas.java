/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria;
import modelo.Administrador;
import modelo.Empleado;
import proyectoveterinaria.RF03.Mascota;
import proyectoveterinaria.RF03.Medicamento;

/**
 *
 * @author EQUIPO
 */
public class GestorMascotas {
    private Mascota[] mascotas = new Mascota[10];
    private int cantidad = 0;
    private String ultimoError = "";
    
    // ---------- REGISTRAR ----------
    public boolean registrar(Mascota m) {
        ultimoError = "";

        String error = validarDatos(m);
        if (error != null) return fallar(error);

        if (posicionPorCodigo(m.getCodigoMascota()) != -1){
            return fallar("Ya existe una mascota con ese Codigo.");
        }
   
        if (cantidad == mascotas.length) ampliarArreglo();
        mascotas[cantidad] = m;
        cantidad++;
        return true;
    }
    
    public boolean modificar(Mascota m) {
        ultimoError = "";

        String error = validarDatos(m);
        if (error != null) return fallar(error);

        int pos = posicionPorCodigo(m.getCodigoMascota());
        if (pos == -1) return fallar("No se encontro una mascota con ese Codigo.");

        Mascota actual = mascotas[pos];

        Mascota otraMascota = buscarPorCodigo(m.getCodigoMascota());
        if (otraMascota != null && otraMascota != actual){
            return fallar("El usuario '" + m.getCodigoMascota() + "' ya esta en uso.");

        }

        mascotas[pos] = m;
        return true;
    }
    
    public boolean eliminar(String codigoMascota) {
        ultimoError = "";

        int pos = posicionPorCodigo(codigoMascota);
        if (pos == -1) return fallar("No se encontro una mascota con ese codigo.");

        for (int i = pos; i < cantidad - 1; i++) {
            mascotas[i] = mascotas[i + 1];   // desplaza a la izquierda
        }
        mascotas[cantidad - 1] = null;
        cantidad--;
        return true;
    }
    
    
     private String validarDatos(Mascota m) {
        if (m == null) return "La mascota no puede ser nula.";

        String error = Mascota.validarMascota(m.getCodigoMascota(), m.getNombre(),
                m.getEspecie(), m.getRaza(), m.getSexo());
        if (error != null){
            return error;
        }
    }
     
     private int posicionPorCodigo(String codigoMascota) {
        if (codigoMascota == null) return -1;
        for (int i = 0; i < cantidad; i++) {
            if (mascotas[i].getCodigoMascota().equals(codigoMascota)) return i;
        }
        return -1;
    }
     
     public Mascota buscarPorCodigo(String codigoMascota) {
        int pos = posicionPorCodigo(codigoMascota);
        return pos == -1 ? null : mascotas[pos];
    }
     
     private void ampliarArreglo() {
        Mascota[] nuevo = new Mascota[mascotas.length * 2];
        for (int i = 0; i < cantidad; i++) {
            nuevo[i] = mascotas[i];
        }
        mascotas = nuevo;
    }
     private boolean fallar(String mensaje) {
        ultimoError = mensaje;
        return false;
    }
    
}
