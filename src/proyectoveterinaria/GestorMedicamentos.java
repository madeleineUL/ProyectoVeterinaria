/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria;

import proyectoveterinaria.RF03.Medicamento;
import utiles.Validador;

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
        if (error != null){
            return fallar(error);
        }

        if (existeCodigo(m.getCodigo())){
            return fallar("Ya existe un medicamento con ese Codigo.");
        }
   
        if (cantidad == medicamentos.length) ampliarArreglo();
        medicamentos[cantidad] = m;
        cantidad++;
        return true;
    }
    
    public boolean modificar(Medicamento m) {
        ultimoError = "";

        String error = validarDatos(m);
        if (error != null){
            return fallar(error);
        }

        int pos = posicionPorCodigo(m.getCodigo());
        if (pos == -1){
            return fallar("No se encontro un medicamento con ese Codigo.");
        }

        Medicamento actual = medicamentos[pos];
        actual.setNombre(m.getNombre());
        actual.setPrecioUnitario(m.getPrecioUnitario());
        actual.setFechaVencimiento(m.getFechaVencimiento());
        actual.setDosisPorKg(m.getDosisPorKg());
        return true;

    }
    
    public boolean eliminar(Medicamento m) {
        if (m == null){
            return fallar("El medicamento no puede ser nulo.");
        }
        return eliminar(m.getCodigo());
    }
    
    public boolean eliminar(String codigo) {
        ultimoError = "";

        int pos = posicionPorCodigo(codigo);
        if (pos == -1){
            return fallar("No se encontro un medicamento con ese codigo.");
        }

        for (int i = pos; i < cantidad - 1; i++) {
            medicamentos[i] = medicamentos[i + 1];   // desplaza a la izquierda
        }
        medicamentos[cantidad - 1] = null;
        cantidad--;
        return true;
    }
    
        public boolean reponerStock(String codigo, int unidades) {
        ultimoError = "";

        Medicamento m = buscarPorCodigo(codigo);
        if (m == null){
            return fallar("No se encontro un medicamento con ese codigo.");
        }
        if (!m.agregarStock(unidades)){
            return fallar("La cantidad a reponer debe ser mayor que 0.");
        }
        return true;
        }
        
        public boolean descontarStock(String codigo, int unidades) {
        if (!puedeUsar(codigo, unidades)){
            return false;
        }
        buscarPorCodigo(codigo).descontarStock(unidades);
        return true;
}
    
    public int getCantidad() { return cantidad; }

    public Medicamento getMedicamento(int i) {
        if (i < 0 || i >= cantidad){
            return null;
        }
        return medicamentos[i];
    }
    
    public boolean puedeUsar(String codigo, int unidades) {
    ultimoError = "";

    Medicamento m = buscarPorCodigo(codigo);
    if (m == null){
        return fallar("No se encontro un medicamento con ese codigo.");
    }

    String problema = m.validarUso(unidades);
    if (problema != null){
        return fallar(problema);
    }
    return true;
}
    
     private String validarDatos(Medicamento m) {
           if (m == null){
               return "El medicamento no puede ser nulo.";
           }
        return Validador.validarMedicamento(m.getCodigo(), m.getNombre(), m.getStock(),
                m.getPrecioUnitario(), m.getFechaVencimiento(), m.getDosisPorKg());
    }

     private int posicionPorCodigo(String codigo) {
        if (codigo == null){
            return -1;
        }
        for (int i = 0; i < cantidad; i++) {
            if (medicamentos[i].getCodigo().equalsIgnoreCase(codigo.trim())){
                return i;
            }
        }
        return -1;
    }
     
     public Medicamento buscarPorCodigo(String codigo) {
        int pos = posicionPorCodigo(codigo);
        if (pos == -1) {
            return null;
        } else {
            return medicamentos[pos];
        }    
     }
     
     public boolean existeCodigo(String codigo) {
        return posicionPorCodigo(codigo) != -1;
    }

     public Medicamento[] listar() {
        Medicamento[] lista = new Medicamento[cantidad];
        for (int i = 0; i < cantidad; i++) {
            lista[i] = medicamentos[i];
        }
        return lista;
    }
     
     public Medicamento[] listarDisponibles() {
        int contador = 0;
        for (int i = 0; i < cantidad; i++) {
            if (!medicamentos[i].estaVencido() && medicamentos[i].getStock() > 0){
                contador++;
            }
        }

        Medicamento[] resultado = new Medicamento[contador];
        int k = 0;
        for (int i = 0; i < cantidad; i++) {
            if (!medicamentos[i].estaVencido() && medicamentos[i].getStock() > 0) {
                resultado[k++] = medicamentos[i];
            }
        }
        return resultado;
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
    
     public String getUltimoError() {
        return ultimoError; 
    }

    
}
