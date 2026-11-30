/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vistaGUI;
import java.awt.BorderLayout;
import java.awt.Color;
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
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import modelo.Empleado;
import proyectoveterinaria.ClinicaVeterinaria;

/**
 *
 * @author EQUIPO
 */
public class Login extends JFrame implements ActionListener {
    
    private final ClinicaVeterinaria clinica;

    private JTextField txtUsuario;
    private JPasswordField txtClave;
    private JButton btnIngresar;
    private JButton btnSalir;

    public Login(ClinicaVeterinaria clinica) {
        this.clinica = clinica;
        construirVentana();
    }

    private void construirVentana() {
        setTitle("Patitas Felices - Iniciar sesion");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 340);
        setLocationRelativeTo(null);   // centrada en la pantalla
        setResizable(false);

        // Encabezado
        JLabel titulo = new JLabel("Clinica Veterinaria Patitas Felices", SwingConstants.CENTER);
        titulo.setFont(Ui.FUENTE_TITULO);
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(BorderFactory.createEmptyBorder(18, 10, 18, 10));
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(Ui.COLOR_PRINCIPAL);
        encabezado.add(titulo, BorderLayout.CENTER);

        // Formulario
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Ui.COLOR_FONDO);
        formulario.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formulario.add(new JLabel("Usuario:"), gbc);
        txtUsuario = new JTextField(15);
        gbc.gridx = 1; gbc.weightx = 1;
        formulario.add(txtUsuario, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formulario.add(new JLabel("Contrasena:"), gbc);
        txtClave = new JPasswordField(15);
        gbc.gridx = 1; gbc.weightx = 1;
        formulario.add(txtClave, gbc);

        // Botones
        btnIngresar = new JButton("Ingresar");
        btnSalir = new JButton("Salir");
        btnIngresar.addActionListener(this);
        btnSalir.addActionListener(this);
        txtUsuario.addActionListener(this);   // Enter en el usuario
        txtClave.addActionListener(this);     // Enter en la contrasena

        JPanel botones = new JPanel();
        botones.setBackground(Ui.COLOR_FONDO);
        botones.add(btnIngresar);
        botones.add(btnSalir);
        botones.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        getRootPane().setDefaultButton(btnIngresar);

        add(encabezado, BorderLayout.NORTH);
        add(formulario, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();

        if (origen == btnSalir) {
            System.exit(0);
        } else if (origen == txtUsuario) {
            txtClave.requestFocus();   // Enter en el usuario pasa a la contrasena
        } else {
            iniciarSesion();           // boton Ingresar o Enter en la contrasena
        }
    }

    private void iniciarSesion() {
        String usuario = txtUsuario.getText();
        String clave = new String(txtClave.getPassword());

        Empleado empleado = clinica.login(usuario, clave);
        if (empleado == null) {
            Ui.error(this, clinica.getUltimoError());
            txtClave.setText("");
            txtClave.requestFocus();
            return;
        }

        new MenuPrincipal(clinica).setVisible(true);
        dispose();
    }
    
}
