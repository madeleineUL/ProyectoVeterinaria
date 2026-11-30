/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package proyectoveterinaria;
import utiles.Comprobante;
public class GestorComprobantes {

    private Comprobante[] comprobantes;
    private int cantidad;
    private int correlativo = 0;

    public GestorComprobantes() {
        comprobantes = new Comprobante[10];
        cantidad = 0;
    }

    public boolean registrar(Comprobante c) {

        if (c == null || c.validarDatos() != null) {
            return false;
        }

        for (int i = 0; i < cantidad; i++) {
            if (comprobantes[i].getNumero() == c.getNumero()) {
                return false;
            }
        }

        if (cantidad == comprobantes.length) {
            ampliarArreglo();
        }

        comprobantes[cantidad] = c;
        cantidad++;

        return true;
    }

    public boolean modificar(Comprobante c) {

        if (c == null || c.validarDatos() != null) {
            return false;
        }

        for (int i = 0; i < cantidad; i++) {

            if (comprobantes[i].getNumero() == c.getNumero()) {
                comprobantes[i] = c;
                return true;
            }
        }

        return false;
    }

    public boolean eliminar(Comprobante c) {

        if (c == null) {
            return false;
        }

        for (int i = 0; i < cantidad; i++) {

            if (comprobantes[i].getNumero() == c.getNumero()) {

                for (int j = i; j < cantidad - 1; j++) {
                    comprobantes[j] = comprobantes[j + 1];
                }

                cantidad--;
                comprobantes[cantidad] = null;

                return true;
            }
        }

        return false;
    }

    public Comprobante[] listar() {

        Comprobante[] resultado = new Comprobante[cantidad];

        for (int i = 0; i < cantidad; i++) {
            resultado[i] = comprobantes[i];
        }

        return resultado;
    }

    private void ampliarArreglo() {

        Comprobante[] nuevo = new Comprobante[comprobantes.length * 2];

        for (int i = 0; i < cantidad; i++) {
            nuevo[i] = comprobantes[i];
        }

        comprobantes = nuevo;
    }
    
    public int getSiguienteNumero() {
        return correlativo + 1; 
    }

    public int getUltimoNumero() {
        return correlativo; 
    }
    
    public int getCantidad() {
        return cantidad; 
    }

    
    public Comprobante buscarPorNumero(int numero) {
        for (int i = 0; i < cantidad; i++) {
            if (comprobantes[i].getNumero() == numero) return comprobantes[i];
        }
        return null;
    }
    
}

