package vistaGUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import modelo.Reporte;
import proyectoveterinaria.ClinicaVeterinaria;
import proyectoveterinaria.RF10.ReporteClientesFrecuentes;
import proyectoveterinaria.RF10.ReporteIngresos;
import proyectoveterinaria.RF10.ReporteServicios;
import proyectoveterinaria.RF10.ReporteVeterinarios;

/**
 * Formulario de reportes (RF10): el administrador elige un reporte y lo ve en una tabla.
 * @author EQUIPO
 */
public class FrmReportes extends JFrame implements ActionListener {

    private static final String REP_INGRESOS = "Ingresos por fecha";
    private static final String REP_SERVICIOS = "Servicios mas solicitados";
    private static final String REP_VETERINARIOS = "Veterinarios con mas atenciones";
    private static final String REP_CLIENTES = "Clientes frecuentes";

    private final ClinicaVeterinaria clinica;

    private JComboBox<String> cboReporte;
    private JButton btnGenerar;
    private JButton btnCerrar;
    private JTable tabla;
    private JLabel lblResumen;

    public FrmReportes(ClinicaVeterinaria clinica) {
        this.clinica = clinica;
        construirVentana();
    }

    private void construirVentana() {
        setTitle("Patitas Felices - Reportes");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(680, 460);
        setLocationRelativeTo(null);

        JLabel titulo = new JLabel("Reportes", SwingConstants.LEFT);
        titulo.setFont(Ui.FUENTE_TITULO);
        titulo.setForeground(Color.WHITE);
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(Ui.COLOR_PRINCIPAL);
        encabezado.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        encabezado.add(titulo, BorderLayout.CENTER);

        cboReporte = new JComboBox<String>(new String[] {
            REP_INGRESOS, REP_SERVICIOS, REP_VETERINARIOS, REP_CLIENTES });
        btnGenerar = new JButton("Generar");
        btnCerrar = new JButton("Cerrar");
        btnGenerar.addActionListener(this);
        btnCerrar.addActionListener(this);

        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        barra.setBackground(Ui.COLOR_FONDO);
        barra.add(new JLabel("Reporte:"));
        barra.add(cboReporte);
        barra.add(btnGenerar);
        barra.add(btnCerrar);

        tabla = new JTable(new DefaultTableModel());
        tabla.setRowHeight(24);
        tabla.setEnabled(false);
        lblResumen = new JLabel(" Elija un reporte y pulse Generar.");
        lblResumen.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(encabezado, BorderLayout.NORTH);
        norte.add(barra, BorderLayout.CENTER);

        add(norte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(lblResumen, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCerrar) {
            dispose();
        } else {
            generar();
        }
    }

    private void generar() {
        String elegido = (String) cboReporte.getSelectedItem();
        Reporte reporte;
        String[] columnas;

        if (REP_INGRESOS.equals(elegido)) {
            reporte = new ReporteIngresos(clinica.getGestorComprobantes());
            columnas = new String[] {"Fecha", "Comprobantes", "Ingresos (S/)"};
        } else if (REP_SERVICIOS.equals(elegido)) {
            reporte = new ReporteServicios(clinica.getGestorCitas(), clinica.getGestorServicios());
            columnas = new String[] {"Codigo", "Servicio", "Solicitudes"};
        } else if (REP_VETERINARIOS.equals(elegido)) {
            reporte = new ReporteVeterinarios(clinica.getGestorEmpleados(), clinica.getGestorCitas());
            columnas = new String[] {"DNI", "Veterinario", "Atenciones finalizadas"};
        } else {
            reporte = new ReporteClientesFrecuentes(clinica.getGestorClientes());
            columnas = new String[] {"Puesto", "DNI", "Cliente", "Atenciones finalizadas"};
        }

        Object[][] datos = reporte.generar();

        DefaultTableModel modelo = new DefaultTableModel(datos, columnas);
        tabla.setModel(modelo);

        DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
        centro.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centro);
        }

        if (datos.length == 0) {
            lblResumen.setText(" No hay datos para este reporte todavia.");
            Ui.info(this, "No hay datos para mostrar en el reporte '" + elegido + "'.");
        } else {
            lblResumen.setText(" " + elegido + ": " + datos.length + " registro(s).");
        }
    }
}
