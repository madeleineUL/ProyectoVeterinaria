/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria;
import modelo.Administrador;
import modelo.Empleado;
import proyectoveterinaria.RF03.Mascota;
import proyectoveterinaria.RF03.Medicamento;
import utiles.Validador;

/**
 *
 * @author EQUIPO
 */
public class GestorMascotas {
    private Mascota[] mascotas = new Mascota[10];
    private int cantidad = 0;
    private int correlativo= 0;
    private String ultimoError = "";
    private final GestorClientes gestorClientes;
    
    public GestorMascotas(GestorClientes gestorClientes){
        this.gestorClientes = gestorClientes;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Mascota[] getMascotas() {
        return mascotas;
    }
    
    
    
    // ---------- REGISTRAR ----------
    public boolean registrar(Mascota m) {
        ultimoError = "";

        String error = validarDatos(m);
        if (error != null) return fallar(error);

        if (posicionPorCodigo(m.getCodigoMascota()) != -1){
            return fallar("Ya existe una mascota con ese Codigo.");
        }
        
        if (m.getPropietario() == null)
            return fallar("La mascota debe estar asociada a un cliente.");
        if (!gestorClientes.existeDNI(m.getPropietario().getDNI()))
            return fallar("El propietario no esta registrado como cliente.");
        if (existeCodigo(m.getCodigoMascota()))
            return fallar("Ya existe una mascota con ese codigo.");
        
   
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
        actual.setNombre(m.getNombre());
        actual.setRaza(m.getRaza());
        actual.setSexo(m.getSexo());
        actual.setFechaNacimiento(m.getFechaNacimiento());
        actual.setPeso(m.getPeso());
        actual.setEstado(m.getEstado());

        mascotas[pos] = m;
        return true;
    }
    
    public boolean eliminar(Mascota m) {
        if (m == null){
            return fallar("La mascota no puede ser nula.");
        }
        return eliminar(m.getCodigoMascota());
    }
    
    public boolean eliminar(String codigoMascota) {
        ultimoError = "";

        int pos = posicionPorCodigo(codigoMascota);
        if (pos == -1){
            return fallar("No se encontro una mascota con ese codigo.");
        }

        for (int i = pos; i < cantidad - 1; i++) {
            mascotas[i] = mascotas[i + 1];   // desplaza a la izquierda
        }
        mascotas[cantidad - 1] = null;
        cantidad--;
        return true;
    }
    
    
    private String validarDatos(Mascota m) {
        if (m == null){
            return "La mascota no puede ser nula.";
        }
        return Validador.validarMascota(m.getCodigoMascota(), m.getNombre(), m.getRaza(),
                m.getSexo(), m.getFechaNacimiento(), m.getPeso(), m.getEstado());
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
        if (pos == -1) {
            return null;
        } else {
            return mascotas[pos];
        }    
     }
     
      public boolean existeCodigo(String codigo) {
        return posicionPorCodigo(codigo) != -1;
    }
     
      public Mascota[] listar() {
        Mascota[] lista = new Mascota[cantidad];
        for (int i = 0; i < cantidad; i++) {
            lista[i] = mascotas[i]; 
            }
        return lista;
    }
      
      public Mascota[] listarPorPropietario(String dniCliente) {
        int contador = 0;
        for (int i = 0; i < cantidad; i++) {
            if (mascotas[i].getPropietario().getDNI().equals(dniCliente)) contador++;
        }

        Mascota[] resultado = new Mascota[contador];
        int k = 0;
        for (int i = 0; i < cantidad; i++) {
            if (mascotas[i].getPropietario().getDNI().equals(dniCliente)) {
                resultado[k++] = mascotas[i];
            }
        }
        return resultado;
    }
     public String generarCodigo() {
        String codigo;
        do {
            correlativo++;
            String numero = "" + correlativo;
            while (numero.length() < 4) {
                numero = "0" + numero;   // agrega ceros a la izquierda hasta tener 4 digitos
            }
            codigo = "M" + numero;
        } while (existeCodigo(codigo));
        return codigo;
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
     
     public String getUltimoError() {
         return ultimoError; 
     }

    
}
