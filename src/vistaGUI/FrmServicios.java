package vistaGUI;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import proyectoveterinaria.ClinicaVeterinaria;
import proyectoveterinaria.GestorServicios;
import proyectoveterinaria.RF04.Servicio;

/**
 * Gestion de servicios (RF04): registrar, modificar y eliminar.
 * @author EQUIPO
 */
public class FrmServicios extends JFrame implements ActionListener {

    private final GestorServicios gestor;

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtCodigo, txtNombre, txtPrecio, txtDuracion;
    private JButton btnNuevo, btnGuardar, btnEliminar, btnCerrar;
    private boolean editando = false;   // false = registrando uno nuevo

    public FrmServicios(ClinicaVeterinaria clinica) {
        this.gestor = clinica.getGestorServicios();
        construirVentana();
        llenarTabla();
        nuevo();
    }

    private void construirVentana() {
        setTitle("Patitas Felices - Gestionar servicios");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(720, 540);
        setLocationRelativeTo(null);

        modelo = Ui.modeloTabla("Codigo", "Nombre", "Precio base (S/)", "Duracion (min)");
        tabla = new JTable(modelo);
        tabla.setRowHeight(24);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionarFila();
        });

        txtCodigo = new JTextField(12);
        txtNombre = new JTextField(20);
        txtPrecio = new JTextField(12);
        txtDuracion = new JTextField(12);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Ui.COLOR_FONDO);
        form.setBorder(BorderFactory.createEmptyBorder(10, 20, 5, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 5, 5, 5);
        g.fill = GridBagConstraints.HORIZONTAL;
        agregarFila(form, g, 0, "Codigo:", txtCodigo, "Nombre:", txtNombre);
        agregarFila(form, g, 1, "Precio base (S/):", txtPrecio, "Duracion (min):", txtDuracion);

        btnNuevo = new JButton("Nuevo");
        btnGuardar = new JButton("Guardar");
        btnEliminar = new JButton("Eliminar");
        btnCerrar = new JButton("Cerrar");
        JButton[] botones = {btnNuevo, btnGuardar, btnEliminar, btnCerrar};
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        panelBotones.setBackground(Ui.COLOR_FONDO);
        for (JButton b : botones) {
            b.addActionListener(this);
            panelBotones.add(b);
        }

        JPanel sur = new JPanel(new BorderLayout());
        sur.add(form, BorderLayout.CENTER);
        sur.add(panelBotones, BorderLayout.SOUTH);

        add(Ui.encabezado("Gestionar servicios"), BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(sur, BorderLayout.SOUTH);
    }

    private void agregarFila(JPanel p, GridBagConstraints g, int fila,
                             String et1, JTextField c1, String et2, JTextField c2) {
        g.gridy = fila;
        g.gridx = 0; g.weightx = 0; p.add(new JLabel(et1), g);
        g.gridx = 1; g.weightx = 1; p.add(c1, g);
        g.gridx = 2; g.weightx = 0; p.add(new JLabel(et2), g);
        g.gridx = 3; g.weightx = 1; p.add(c2, g);
    }

    private void llenarTabla() {
        modelo.setRowCount(0);
        Servicio[] lista = gestor.listar();
        for (int i = 0; i < lista.length; i++) {
            modelo.addRow(new Object[] {lista[i].getCodigo(), lista[i].getNombre(),
                lista[i].getPrecioBase(), lista[i].getDuracionEstimada()});
        }
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        Servicio s = gestor.buscarPorCodigo((String) modelo.getValueAt(fila, 0));
        if (s == null) return;
        txtCodigo.setText(s.getCodigo());
        txtNombre.setText(s.getNombre());
        txtPrecio.setText(String.valueOf(s.getPrecioBase()));
        txtDuracion.setText(String.valueOf(s.getDuracionEstimada()));
        editando = true;
        txtCodigo.setEnabled(false);   // el codigo identifica al servicio: no se cambia
        btnEliminar.setEnabled(true);
    }

    private void nuevo() {
        tabla.clearSelection();
        txtCodigo.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtDuracion.setText("");
        txtCodigo.setEnabled(true);
        btnEliminar.setEnabled(false);
        editando = false;
        txtCodigo.requestFocus();
    }

    private void guardar() {
        double precio = Ui.aDecimal(txtPrecio.getText());
        int duracion = Ui.aEntero(txtDuracion.getText());
        if (precio < 0) {
            Ui.error(this, "El precio debe ser un numero (ejemplo: 45.50).");
            return;
        }
        if (duracion < 0) {
            Ui.error(this, "La duracion debe ser un numero entero de minutos.");
            return;
        }
        Servicio s = new Servicio(txtCodigo.getText().trim(), txtNombre.getText().trim(), precio, duracion);
        boolean ok = editando ? gestor.modificar(s) : gestor.registrar(s);
        if (!ok) {
            Ui.error(this, gestor.getUltimoError());
            return;
        }
        Ui.info(this, editando ? "Servicio modificado." : "Servicio registrado.");
        llenarTabla();
        nuevo();
    }

    private void eliminar() {
        if (!editando) return;
        String codigo = txtCodigo.getText();
        if (!Ui.confirmar(this, "Eliminar el servicio " + codigo + "?")) return;
        if (!gestor.eliminar(codigo)) {
            Ui.error(this, gestor.getUltimoError());
            return;
        }
        llenarTabla();
        nuevo();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object o = e.getSource();
        if (o == btnNuevo) nuevo();
        else if (o == btnGuardar) guardar();
        else if (o == btnEliminar) eliminar();
        else dispose();
    }
}
