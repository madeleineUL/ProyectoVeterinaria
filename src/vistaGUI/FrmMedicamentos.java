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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import proyectoveterinaria.ClinicaVeterinaria;
import proyectoveterinaria.GestorMedicamentos;
import proyectoveterinaria.RF03.Medicamento;

/**
 * Gestion de medicamentos e inventario (RF07): registrar, modificar, eliminar y reponer stock.
 * @author EQUIPO
 */
public class FrmMedicamentos extends JFrame implements ActionListener {

    private final GestorMedicamentos gestor;

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtCodigo, txtNombre, txtStock, txtPrecio, txtVence, txtDosis;
    private JButton btnNuevo, btnGuardar, btnEliminar, btnReponer, btnCerrar;
    private boolean editando = false;

    public FrmMedicamentos(ClinicaVeterinaria clinica) {
        this.gestor = clinica.getGestorMedicamentos();
        construirVentana();
        llenarTabla();
        nuevo();
    }

    private void construirVentana() {
        setTitle("Patitas Felices - Gestionar medicamentos");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(820, 590);
        setLocationRelativeTo(null);

        modelo = Ui.modeloTabla("Codigo", "Nombre", "Stock", "Precio (S/)",
                "Vence", "Dosis por kg", "Estado");
        tabla = new JTable(modelo);
        tabla.setRowHeight(24);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionarFila();
        });

        txtCodigo = new JTextField(10);
        txtNombre = new JTextField(16);
        txtStock = new JTextField(10);
        txtPrecio = new JTextField(10);
        txtVence = new JTextField(10);
        txtDosis = new JTextField(10);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Ui.COLOR_FONDO);
        form.setBorder(BorderFactory.createEmptyBorder(10, 20, 5, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 5, 5, 5);
        g.fill = GridBagConstraints.HORIZONTAL;
        fila(form, g, 0, "Codigo:", txtCodigo, "Nombre:", txtNombre);
        fila(form, g, 1, "Stock inicial:", txtStock, "Precio unitario (S/):", txtPrecio);
        fila(form, g, 2, "Vence (dd/MM/yyyy):", txtVence, "Dosis por kg:", txtDosis);

        btnNuevo = new JButton("Nuevo");
        btnGuardar = new JButton("Guardar");
        btnEliminar = new JButton("Eliminar");
        btnReponer = new JButton("Reponer stock");
        btnCerrar = new JButton("Cerrar");
        JButton[] botones = {btnNuevo, btnGuardar, btnEliminar, btnReponer, btnCerrar};
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        panelBotones.setBackground(Ui.COLOR_FONDO);
        for (JButton b : botones) {
            b.addActionListener(this);
            panelBotones.add(b);
        }

        JPanel sur = new JPanel(new BorderLayout());
        sur.add(form, BorderLayout.CENTER);
        sur.add(panelBotones, BorderLayout.SOUTH);

        add(Ui.encabezado("Gestionar medicamentos"), BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(sur, BorderLayout.SOUTH);
    }

    private void fila(JPanel p, GridBagConstraints g, int fila,
                      String et1, JTextField c1, String et2, JTextField c2) {
        g.gridy = fila;
        g.gridx = 0; g.weightx = 0; p.add(new JLabel(et1), g);
        g.gridx = 1; g.weightx = 1; p.add(c1, g);
        g.gridx = 2; g.weightx = 0; p.add(new JLabel(et2), g);
        g.gridx = 3; g.weightx = 1; p.add(c2, g);
    }

    private void llenarTabla() {
        modelo.setRowCount(0);
        Medicamento[] lista = gestor.listar();
        for (int i = 0; i < lista.length; i++) {
            Medicamento m = lista[i];
            String estado = m.estaVencido() ? "VENCIDO" : (m.getStock() == 0 ? "Agotado" : "Disponible");
            modelo.addRow(new Object[] {m.getCodigo(), m.getNombre(), m.getStock(),
                m.getPrecioUnitario(), m.getFechaVencimiento(), m.getDosisPorKg(), estado});
        }
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        Medicamento m = gestor.buscarPorCodigo((String) modelo.getValueAt(fila, 0));
        if (m == null) return;
        txtCodigo.setText(m.getCodigo());
        txtNombre.setText(m.getNombre());
        txtStock.setText(String.valueOf(m.getStock()));
        txtPrecio.setText(String.valueOf(m.getPrecioUnitario()));
        txtVence.setText(m.getFechaVencimiento());
        txtDosis.setText(String.valueOf(m.getDosisPorKg()));
        editando = true;
        txtCodigo.setEnabled(false);
        txtStock.setEnabled(false);   // el stock solo cambia con "Reponer stock"
        btnEliminar.setEnabled(true);
        btnReponer.setEnabled(true);
    }

    private void nuevo() {
        tabla.clearSelection();
        txtCodigo.setText("");
        txtNombre.setText("");
        txtStock.setText("");
        txtPrecio.setText("");
        txtVence.setText("");
        txtDosis.setText("");
        txtCodigo.setEnabled(true);
        txtStock.setEnabled(true);
        btnEliminar.setEnabled(false);
        btnReponer.setEnabled(false);
        editando = false;
        txtCodigo.requestFocus();
    }

    private void guardar() {
        int stock = editando ? gestor.buscarPorCodigo(txtCodigo.getText()).getStock()
                             : Ui.aEntero(txtStock.getText());
        double precio = Ui.aDecimal(txtPrecio.getText());
        double dosis = Ui.aDecimal(txtDosis.getText());
        if (stock < 0 && !editando) {
            Ui.error(this, "El stock debe ser un numero entero (0 o mas).");
            return;
        }
        if (precio < 0) {
            Ui.error(this, "El precio debe ser un numero (ejemplo: 12.50).");
            return;
        }
        if (dosis < 0) {
            Ui.error(this, "La dosis por kilo debe ser un numero (ejemplo: 0.5).");
            return;
        }
        Medicamento m = new Medicamento(txtCodigo.getText().trim(), txtNombre.getText().trim(),
                stock, precio, txtVence.getText().trim(), dosis);
        boolean ok = editando ? gestor.modificar(m) : gestor.registrar(m);
        if (!ok) {
            Ui.error(this, gestor.getUltimoError());
            return;
        }
        Ui.info(this, editando ? "Medicamento modificado." : "Medicamento registrado.");
        llenarTabla();
        nuevo();
    }

    private void eliminar() {
        if (!editando) return;
        String codigo = txtCodigo.getText();
        if (!Ui.confirmar(this, "Eliminar el medicamento " + codigo + "?")) return;
        if (!gestor.eliminar(codigo)) {
            Ui.error(this, gestor.getUltimoError());
            return;
        }
        llenarTabla();
        nuevo();
    }

    private void reponer() {
        if (!editando) return;
        String codigo = txtCodigo.getText();
        String texto = JOptionPane.showInputDialog(this, "Unidades a reponer de " + codigo + ":",
                "Reponer stock", JOptionPane.QUESTION_MESSAGE);
        if (texto == null) return;   // cancelo
        int unidades = Ui.aEntero(texto);
        if (unidades <= 0) {
            Ui.error(this, "Ingrese un numero entero mayor que 0.");
            return;
        }
        if (!gestor.reponerStock(codigo, unidades)) {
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
        else if (o == btnReponer) reponer();
        else dispose();
    }
}
