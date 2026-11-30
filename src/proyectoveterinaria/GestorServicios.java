/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria;
import proyectoveterinaria.RF04.Servicio;
import utiles.Validador;

/**
 *
 * @author EQUIPO
 */
public class GestorServicios {
    
    private Servicio[] servicios = new Servicio[10];
    private int cantidad = 0;
    private String ultimoError = "";

    public int getCantidad() {
        return cantidad; 
    }

    
    // ---------- REGISTRAR ----------
    public boolean registrar(Servicio s) {
        ultimoError = "";

        String error = validarDatos(s);
        if (error != null){
            return fallar(error);
        }

        if (existeCodigo(s.getCodigo())){
            return fallar("Ya existe un servicio con ese codigo.");
        }
        if (posicionPorNombre(s.getNombre()) != -1){
            return fallar("Ya existe un servicio con ese nombre.");
        }

        if (cantidad == servicios.length){
            ampliarArreglo();
        }
        servicios[cantidad] = s;
        cantidad++;
        return true;
    }
    
    public boolean modificar(Servicio s) {
        ultimoError = "";

        String error = validarDatos(s);
        if (error != null) return fallar(error);

        int pos = posicionPorCodigo(s.getCodigo());
        if (pos == -1) return fallar("No se encontro un servicio con ese codigo.");

        int posNombre = posicionPorNombre(s.getNombre());
        if (posNombre != -1 && posNombre != pos) return fallar("Ya existe otro servicio con ese nombre.");

        Servicio actual = servicios[pos];
        actual.setNombre(s.getNombre());
        actual.setPrecioBase(s.getPrecioBase());
        actual.setDuracionEstimada(s.getDuracionEstimada());
        return true;
    }
    
     public boolean eliminar(Servicio s) {
        if (s == null) return fallar("El servicio no puede ser nulo.");
        return eliminar(s.getCodigo());
    }

    public boolean eliminar(String codigo) {
        ultimoError = "";

        int pos = posicionPorCodigo(codigo);
        if (pos == -1) return fallar("No se encontro un servicio con ese codigo.");

        for (int i = pos; i < cantidad - 1; i++) {
            servicios[i] = servicios[i + 1];   // desplaza a la izquierda
        }
        servicios[cantidad - 1] = null;
        cantidad--;
        return true;
    }
    
    public boolean cargarPredeterminados() {
        boolean todosOk = true;
        if (!registrar(new Servicio("S001", "Consulta medica", 50.0, 30))) todosOk = false;
        if (!registrar(new Servicio("S002", "Vacunacion", 40.0, 20))) todosOk = false;
        if (!registrar(new Servicio("S003", "Bano", 35.0, 45))) todosOk = false;
        if (!registrar(new Servicio("S004", "Peluqueria", 45.0, 60))) todosOk = false;
        if (!registrar(new Servicio("S005", "Hospitalizacion", 120.0, 1440))) todosOk = false;
        if (!registrar(new Servicio("S006", "Cirugia menor", 250.0, 90))) todosOk = false;
        return todosOk;
    }
    
    public Servicio buscarPorCodigo(String codigo) {
        int pos = posicionPorCodigo(codigo);
        if (pos == -1) {
            return null;
        } else {
            return servicios[pos];
        }    
    }

    public boolean existeCodigo(String codigo) {
        return posicionPorCodigo(codigo) != -1;
    }
    
     private int posicionPorCodigo(String codigo) {
        if (codigo == null) return -1;
        for (int i = 0; i < cantidad; i++) {
            if (servicios[i].getCodigo().equalsIgnoreCase(codigo.trim())) return i;
        }
        return -1;
    }

    private int posicionPorNombre(String nombre) {
        if (nombre == null) return -1;
        for (int i = 0; i < cantidad; i++) {
            if (servicios[i].getNombre().equalsIgnoreCase(nombre.trim())) return i;
        }
        return -1;
    }
    
    private String validarDatos(Servicio s) {
        if (s == null) return "El servicio no puede ser nulo.";
        return Validador.validarServicio(s.getCodigo(), s.getNombre(),
                s.getPrecioBase(), s.getDuracionEstimada());
    }
    
     private void ampliarArreglo() {
        Servicio[] nuevo = new Servicio[servicios.length * 2];
        for (int i = 0; i < cantidad; i++) {
            nuevo[i] = servicios[i];
        }
        servicios = nuevo;
    }
     public Servicio[] listar() {
        Servicio[] lista = new Servicio[cantidad];
        for (int i = 0; i < cantidad; i++) {
            lista[i] = servicios[i];
        }
        return lista;
    }
     
     private boolean fallar(String mensaje) {
        ultimoError = mensaje;
        return false;
    }
     
     public String getUltimoError() {
         return ultimoError; 
     }
    
    
}
