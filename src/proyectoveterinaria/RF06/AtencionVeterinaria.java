/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoveterinaria.RF06;

import proyectoveterinaria.RF03.Medicamento;
import proyectoveterinaria.RF04.Servicio;
import proyectovteterinaria.RF05.Cita;
import utiles.Comprobante;
import utiles.DetalleComprobante;

/**
 *
 * @author EQUIPO
 */
public class AtencionVeterinaria {
    
    private Cita cita;
    private String diagnostico = "";
    private String observaciones = "";
    private String tratamiento = "";
    private MedicamentoSuministrado[] medicamentos = new MedicamentoSuministrado[5];
    private int cantidadMedicamentos = 0;
    private CambioEstado[] historial = new CambioEstado[5];
    private int cantidadCambios = 0;

    private Comprobante comprobante;   

    public AtencionVeterinaria(Cita cita) {
        this.cita = cita;
    }

    public Cita getCita() {
        return cita; 
    }
    public String getDiagnostico() {
        return diagnostico; 
    }
    public String getObservaciones() {
        return observaciones; 
    }
    public String getTratamiento() {
        return tratamiento; 
    }
    public Comprobante getComprobante() {
        return comprobante; 
    }

    public EstadoAtencion getEstado() {
        return new EstadoAtencion(cita.getEstado());
    }

    public void setComprobante(Comprobante comprobante) {
        this.comprobante = comprobante;
    }

    public String registrarDatosClinicos(String diagnostico, String observaciones, String tratamiento) {
        String error = validarModificable();
        if (error != null){
            return error;
        }
        if (diagnostico == null) {
            this.diagnostico = "";
        } else {
            this.diagnostico = diagnostico.trim();
        }       

        if (observaciones == null) {
            this.observaciones = "";
        } else {
            this.observaciones = observaciones.trim();
        }

        if (tratamiento == null) {
            this.tratamiento = "";
        } else {
            this.tratamiento = tratamiento.trim();
        }

        return null;
    }

    public String agregarMedicamento(Medicamento m, int cantidad) {
        String error = validarModificable();
        if (error != null){
            return error;
        }
        if (m == null){
            return "Debe seleccionar un medicamento.";
        }
        if (cantidad <= 0){
            return "La cantidad debe ser mayor que 0.";
        }

        int pos = posicionMedicamento(m.getCodigo());
        int total = cantidad + (pos == -1 ? 0 : medicamentos[pos].getCantidad());

        String problema = m.validarUso(total);   // vencido o stock insuficiente
        if (problema != null){
            return problema;
        }

        if (pos != -1) {
            medicamentos[pos].sumarCantidad(cantidad);
            return null;
        }

        if (cantidadMedicamentos == medicamentos.length){
            ampliarMedicamentos();
        }
        medicamentos[cantidadMedicamentos] = new MedicamentoSuministrado(m, cantidad);
        cantidadMedicamentos++;
        return null;
    }

    public int getCantidadMedicamentos() { return cantidadMedicamentos; }

    public MedicamentoSuministrado getMedicamentoSuministrado(int i) {
        if (i < 0 || i >= cantidadMedicamentos) return null;
        return medicamentos[i];
    }

    // ---------- Estados ----------
    public String cambiarEstado(String nuevo) {
        String error = cita.validarCambioEstado(nuevo);
        if (error != null) return error;

        if (Cita.estadoFinalizada.equals(nuevo)) {
            error = validarFinalizacion();
            if (error != null) return error;
        }

        EstadoAtencion anterior = getEstado();
        cita.cambiarEstado(nuevo);
        registrarCambio(new CambioEstado(anterior, getEstado()));
        return null;
    }

    public String validarFinalizacion() {
        String error = cita.validarCambioEstado(Cita.estadoFinalizada);
        if (error != null) return error;
        if (diagnostico.isEmpty()) return "Para finalizar debe registrar el diagnostico.";
        if (tratamiento.isEmpty()) return "Para finalizar debe registrar el tratamiento.";
        return null;
    }
    public String validarMedicamentos() {
        for (int i = 0; i < cantidadMedicamentos; i++) {
            String problema = medicamentos[i].getMedicamento().validarUso(medicamentos[i].getCantidad());
            if (problema != null){
                return problema;
            }
        }
        return null;
    }

    // ---------- Historial ----------

    public CambioEstado[] getHistorial() {
        CambioEstado[] copia = new CambioEstado[cantidadCambios];
        for (int i = 0; i < cantidadCambios; i++) {
            copia[i] = historial[i];
        }
        return copia;
    }
    public void volcarEnComprobante(Comprobante c) {
        Servicio servicio = cita.getServicioSolicitado();
        c.agregarDetalle(new DetalleComprobante(servicio.getNombre(), 1, servicio.getPrecioBase(), true));

        for (int i = 0; i < cantidadMedicamentos; i++) {
            Medicamento m = medicamentos[i].getMedicamento();
            c.agregarDetalle(new DetalleComprobante(m.getNombre(), medicamentos[i].getCantidad(),
                    m.getPrecioUnitario()));
        }
    }

    // ---------- Metodos privados ----------

    private String validarModificable() {
        String estado = cita.getEstado();
        if (estado.equals(Cita.estadoFinalizada)){
            return "Una atencion finalizada no puede modificarse.";
        }
        if (estado.equals(Cita.estadoCancelada)){
            return "Una atencion cancelada no puede modificarse.";
        }
        if (!estado.equals(Cita.estadoEnAtencion))
            return "Primero debe iniciar la atencion (estado actual: " + estado + ").";
        return null;
    }

    private int posicionMedicamento(String codigo) {
        for (int i = 0; i < cantidadMedicamentos; i++) {
            if (medicamentos[i].getMedicamento().getCodigo().equalsIgnoreCase(codigo)) return i;
        }
        return -1;
    }

    private void registrarCambio(CambioEstado cambio) {
        if (cantidadCambios == historial.length) {
            CambioEstado[] nuevo = new CambioEstado[historial.length * 2];
            for (int i = 0; i < cantidadCambios; i++) {
                nuevo[i] = historial[i];
            }
            historial = nuevo;
        }
        historial[cantidadCambios] = cambio;
        cantidadCambios++;
    }

    private void ampliarMedicamentos() {
        MedicamentoSuministrado[] nuevo = new MedicamentoSuministrado[medicamentos.length * 2];
        for (int i = 0; i < cantidadMedicamentos; i++) {
            nuevo[i] = medicamentos[i];
        }
        medicamentos = nuevo;
    }

    @Override
    public String toString() {
        return "Atencion de la cita #" + cita.getNumCorrelativo() + " - "
                + cita.getMascota().getNombre() + " (" + cita.getEstado() + ")";
    }
 
}
