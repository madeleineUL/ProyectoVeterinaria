    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria;
import modelo.Cliente;
import java.util.Scanner;
import utiles.Validador;
/**
 *
 * @author daniel
 */
public class GestorClientes {

     private Cliente[] clientes = new Cliente[10];
    private int cantidad = 0;
    private String ultimoError = "";

    // ---------- REGISTRAR ----------
    public boolean registrar(Cliente c) {
        ultimoError = "";

        String error = validarDatos(c);
        if (error != null){
            return fallar(error);
        }

        if (existeDNI(c.getDNI())){
            return fallar("Ya existe un cliente con ese DNI.");
        }

        if (cantidad == clientes.length) ampliarArreglo();
        clientes[cantidad] = c;
        cantidad++;
        return true;
    }

    // ---------- MODIFICAR ----------
    public boolean modificar(Cliente c) {
        ultimoError = "";

        String error = validarDatos(c);
        if (error != null)
            return fallar(error);

        int pos = posicionPorDNI(c.getDNI());
        if (pos == -1){
            return fallar("No se encontro un cliente con ese DNI.");
        }

        Cliente actual = clientes[pos];
        actual.setNombre(c.getNombre());
        actual.setApellido(c.getApellido());
        actual.setTelefono(c.getTelefono());
        actual.setCorreo(c.getCorreo());
        actual.setDireccion(c.getDireccion());
        return true;

    }

    // ---------- ELIMINAR ----------
    public Cliente eliminar(String dni) {
        ultimoError = "";

        int pos = posicionPorDNI(dni);
        if (pos == -1) {
            ultimoError = "No se encontro un cliente con ese DNI.";
            return null;
        }

        Cliente eliminado = clientes[pos];
        for (int i = pos; i < cantidad - 1; i++) {
            clientes[i] = clientes[i + 1];   // desplaza a la izquierda
        }
        clientes[cantidad - 1] = null;
        cantidad--;
        return eliminado;
    }

    // ---------- BUSCAR ----------
    public Cliente buscarPorDNI(String dni) {
        int pos = posicionPorDNI(dni);
        return pos == -1 ? null : clientes[pos];
    }

    public boolean existeDNI(String dni) {
        return posicionPorDNI(dni) != -1;
    }

    // ---------- LISTAR ----------
    public Cliente[] listar() {
        Cliente[] lista = new Cliente[cantidad];
        for (int i = 0; i < cantidad; i++) {
            lista[i] = clientes[i];
        }
        return lista;
    }

    // ---------- GETTERS ----------
    public int getCantidad() { return cantidad; }

    public Cliente getCliente(int i) {
        if (i < 0 || i >= cantidad){
            return null;
        }
        return clientes[i];
    }

    public String getUltimoError() {
        return ultimoError; 
    }

    // ---------- METODOS PRIVADOS AUXILIARES ----------
    private String validarDatos(Cliente c) {
        if (c == null){
            return "El cliente no puede ser nulo.";
        }
        return Validador.validarCliente(c.getDNI(), c.getNombre(), c.getApellido(),
                c.getTelefono(), c.getCorreo(), c.getDireccion());
    }

    private boolean fallar(String mensaje) {
        ultimoError = mensaje;
        return false;
    }

    private int posicionPorDNI(String dni) {
        if (dni == null){
            return -1;
        }
        for (int i = 0; i < cantidad; i++) {
            if (clientes[i].getDNI().equals(dni)){
                return i;
            }
        }
        return -1;
    }

    private void ampliarArreglo() {
        Cliente[] nuevo = new Cliente[clientes.length * 2];
        for (int i = 0; i < cantidad; i++) {
            nuevo[i] = clientes[i];
        }
        clientes = nuevo;
    }
}
