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
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import modelo.Administrador;
import modelo.Empleado;
import modelo.Recepcionista;
import modelo.Veterinario;
import proyectoveterinaria.ClinicaVeterinaria;
import proyectoveterinaria.GestorEmpleados;

/**
 * Gestion de empleados (RF01): registrar, modificar y eliminar
 * administradores, recepcionistas y veterinarios.
 * @author EQUIPO
 */
public class FrmEmpleados extends JFrame implements ActionListener {

    private final ClinicaVeterinaria clinica;
    private final GestorEmpleados gestor;

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtDni, txtNombre, txtApellido, txtUsuario, txtHorario;
    private JPasswordField txtClave;
    private JComboBox<String> cboRol;
    private JLabel lblHorario;
    private JButton btnNuevo, btnGuardar, btnEliminar, btnCerrar;
    private boolean editando = false;

    public FrmEmpleados(ClinicaVeterinaria clinica) {
        this.clinica = clinica;
        this.gestor = clinica.getGestorEmpleados();
        construirVentana();
        llenarTabla();
        nuevo();
    }

    private void construirVentana() {
        setTitle("Patitas Felices - Gestionar empleados");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(820, 600);
        setLocationRelativeTo(null);

        modelo = Ui.modeloTabla("DNI", "Nombres", "Apellidos", "Usuario", "Rol", "Horario");
        tabla = new JTable(modelo);
        tabla.setRowHeight(24);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionarFila();
        });

        txtDni = new JTextField(10);
        txtNombre = new JTextField(14);
        txtApellido = new JTextField(14);
        txtUsuario = new JTextField(10);
        txtClave = new JPasswordField(10);
        txtHorario = new JTextField(10);
        cboRol = new JComboBox<String>(new String[] {
            Empleado.rolAdministrador, Empleado.rolRecepcion, Empleado.rolVeterinario});
        cboRol.addActionListener(this);
        lblHorario = new JLabel("Horario (08:00-16:00):");

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Ui.COLOR_FONDO);
        form.setBorder(BorderFactory.createEmptyBorder(10, 20, 5, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 5, 5, 5);
        g.fill = GridBagConstraints.HORIZONTAL;
        fila(form, g, 0, new JLabel("DNI:"), txtDni, new JLabel("Rol:"), cboRol);
        fila(form, g, 1, new JLabel("Nombres:"), txtNombre, new JLabel("Apellidos:"), txtApellido);
        fila(form, g, 2, new JLabel("Usuario:"), txtUsuario, new JLabel("Contrasena:"), txtClave);
        fila(form, g, 3, lblHorario, txtHorario, new JLabel(""), new JLabel(""));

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

        add(Ui.encabezado("Gestionar empleados"), BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(sur, BorderLayout.SOUTH);
    }

    private void fila(JPanel p, GridBagConstraints g, int fila,
                      JLabel et1, java.awt.Component c1, JLabel et2, java.awt.Component c2) {
        g.gridy = fila;
        g.gridx = 0; g.weightx = 0; p.add(et1, g);
        g.gridx = 1; g.weightx = 1; p.add(c1, g);
        g.gridx = 2; g.weightx = 0; p.add(et2, g);
        g.gridx = 3; g.weightx = 1; p.add(c2, g);
    }

    /** El horario solo aplica a los veterinarios. */
    private void actualizarHorario() {
        boolean esVet = Empleado.rolVeterinario.equals(cboRol.getSelectedItem());
        txtHorario.setEnabled(esVet);
        lblHorario.setEnabled(esVet);
        if (!esVet) txtHorario.setText("");
    }

    private void llenarTabla() {
        modelo.setRowCount(0);
        Empleado[] lista = gestor.listar();
        for (int i = 0; i < lista.length; i++) {
            Empleado emp = lista[i];
            String horario = (emp instanceof Veterinario) ? ((Veterinario) emp).getHorario() : "-";
            modelo.addRow(new Object[] {emp.getDNI(), emp.getNombre(), emp.getApellido(),
                emp.getUsuario(), emp.getRol(), horario});
        }
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        Empleado emp = gestor.buscarPorDNI((String) modelo.getValueAt(fila, 0));
        if (emp == null) return;
        txtDni.setText(emp.getDNI());
        txtNombre.setText(emp.getNombre());
        txtApellido.setText(emp.getApellido());
        txtUsuario.setText(emp.getUsuario());
        txtClave.setText(emp.getContraseña());
        cboRol.setSelectedItem(emp.getRol());
        actualizarHorario();
        if (emp instanceof Veterinario) txtHorario.setText(((Veterinario) emp).getHorario());
        editando = true;
        txtDni.setEnabled(false);   // el DNI identifica al empleado: no se cambia
        btnEliminar.setEnabled(true);
    }

    private void nuevo() {
        tabla.clearSelection();
        txtDni.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtUsuario.setText("");
        txtClave.setText("");
        txtHorario.setText("");
        cboRol.setSelectedIndex(1);   // Recepcionista por defecto
        actualizarHorario();
        txtDni.setEnabled(true);
        btnEliminar.setEnabled(false);
        editando = false;
        txtDni.requestFocus();
    }

    private void guardar() {
        String dni = txtDni.getText().trim();
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String clave = new String(txtClave.getPassword());
        String rol = (String) cboRol.getSelectedItem();

        Empleado emp;
        if (Empleado.rolAdministrador.equals(rol)) {
            emp = new Administrador(dni, nombre, apellido, usuario, clave);
        } else if (Empleado.rolRecepcion.equals(rol)) {
            emp = new Recepcionista(dni, nombre, apellido, usuario, clave);
        } else {
            String horario = txtHorario.getText().trim();
            if (!horario.matches("\\d{1,2}:\\d{2}-\\d{1,2}:\\d{2}")) {
                Ui.error(this, "El horario del veterinario debe tener el formato HH:mm-HH:mm (ejemplo: 08:00-16:00).");
                return;
            }
            if (!horarioCoherente(horario)) {
                Ui.error(this, "El horario no es valido: la hora de inicio debe ser menor que la de fin (0 a 24).");
                return;
            }
            emp = new Veterinario(dni, nombre, apellido, usuario, clave, horario);
        }

        boolean ok = editando ? gestor.modificar(emp) : gestor.registrar(emp);
        if (!ok) {
            Ui.error(this, gestor.getUltimoError());
            return;
        }
        // si se modifico a la persona que tiene la sesion abierta, se vuelve a iniciar con los datos nuevos
        if (editando && clinica.getEmpleadoActual() != null
                && clinica.getEmpleadoActual().getDNI().equals(dni)) {
            clinica.login(usuario, clave);
        }
        Ui.info(this, editando ? "Empleado modificado." : "Empleado registrado.");
        llenarTabla();
        nuevo();
    }

    private boolean horarioCoherente(String horario) {
        String[] p = horario.split("-");
        int ini = Integer.parseInt(p[0].split(":")[0]);
        int fin = Integer.parseInt(p[1].split(":")[0]);
        return ini >= 0 && fin <= 24 && ini < fin;
    }

    private void eliminar() {
        if (!editando) return;
        String dni = txtDni.getText();
        Empleado actual = clinica.getEmpleadoActual();
        if (actual != null && actual.getDNI().equals(dni)) {
            Ui.error(this, "No puede eliminar la cuenta con la que inicio sesion.");
            return;
        }
        if (!Ui.confirmar(this, "Eliminar al empleado con DNI " + dni + "?")) return;
        if (!gestor.eliminar(dni)) {
            Ui.error(this, gestor.getUltimoError());
            return;
        }
        llenarTabla();
        nuevo();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object o = e.getSource();
        if (o == cboRol) actualizarHorario();
        else if (o == btnNuevo) nuevo();
        else if (o == btnGuardar) guardar();
        else if (o == btnEliminar) eliminar();
        else if (o == btnCerrar) dispose();
    }
}
