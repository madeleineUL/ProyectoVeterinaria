/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria;

import proyectoveterinaria.RF03.Medicamento;

/**
 *
 * @author EQUIPO
 */
public class GestorMedicamentos {
    private Medicamento[] medicamentos = new Medicamento[10];
    private int cantidad = 0;
    private String ultimoError = "";
    
    // ---------- REGISTRAR ----------
    public boolean registrar(Medicamento m) {
        ultimoError = "";

        String error = validarDatos(m);
        if (error != null) return fallar(error);

        if (posicionPorCodigo(m.getCodigo()) != -1){
            return fallar("Ya existe una mascota con ese Codigo.");
        }
   
        if (cantidad == medicamentos.length) ampliarArreglo();
        medicamentos[cantidad] = m;
        cantidad++;
        return true;
    }
    
    public boolean modificar(Medicamento m) {
        ultimoError = "";

        String error = validarDatos(m);
        if (error != null) return fallar(error);

        int pos = posicionPorCodigo(m.getCodigo());
        if (pos == -1) return fallar("No se encontro una medicina con ese Codigo.");

        Medicamento actual = medicamentos[pos];

        Medicamento otroMedicamento = buscarPorCodigo(m.getCodigo());
        if (otroMedicamento != null && otroMedicamento != actual){
            return fallar("El usuario '" + m.getCodigo() + "' ya esta en uso.");

        }

        medicamentos[pos] = m;
        return true;
    }
    
    public boolean eliminar(String codigo) {
        ultimoError = "";

        int pos = posicionPorCodigo(codigo);
        if (pos == -1) return fallar("No se encontro una medicina con ese codigo.");

        for (int i = pos; i < cantidad - 1; i++) {
            medicamentos[i] = medicamentos[i + 1];   // desplaza a la izquierda
        }
        medicamentos[cantidad - 1] = null;
        cantidad--;
        return true;
    }
    
    
     private String validarDatos(Medicamento m) {
        if (m == null) return "El medicamento no puede ser nulo.";

        String error = Medicamento.validarMascota(m.getCodigoMascota(), m.getNombre(),
                m.getEspecie(), m.getRaza(), m.getSexo());
        if (error != null){
            return error;
        }
    }
     
     private int posicionPorCodigo(String codigo) {
        if (codigo == null) return -1;
        for (int i = 0; i < cantidad; i++) {
            if (medicamentos[i].getCodigo().equals(codigo)) return i;
        }
        return -1;
    }
     
     public Medicamento buscarPorCodigo(String codigoMascota) {
        int pos = posicionPorCodigo(codigoMascota);
        return pos == -1 ? null : medicamentos[pos];
    }
     
     private void ampliarArreglo() {
        Medicamento[] nuevo = new Medicamento[medicamentos.length * 2];
        for (int i = 0; i < cantidad; i++) {
            nuevo[i] = medicamentos[i];
        }
        medicamentos = nuevo;
    }
     private boolean fallar(String mensaje) {
        ultimoError = mensaje;
        return false;
    }
    
    
}
