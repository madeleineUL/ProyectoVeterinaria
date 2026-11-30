/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vistaGUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import modelo.Empleado;
import proyectoveterinaria.ClinicaVeterinaria;


/**
 *
 * @author EQUIPO
 */
public class MenuPrincipal extends JFrame implements ActionListener {
    private final ClinicaVeterinaria clinica;

    private JMenuItem itemCerrarSesion;
    private JMenuItem itemSalir;

    public MenuPrincipal(ClinicaVeterinaria clinica) {
        this.clinica = clinica;
        construirVentana();
    }

    private void construirVentana() {
        Empleado actual = clinica.getEmpleadoActual();

        setTitle("Patitas Felices - Menu principal");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);   // se maneja con confirmacion
        setSize(620, 460);
        setLocationRelativeTo(null);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                salir();
            }
        });

        // Barra de menu: Sesion
        JMenuBar barra = new JMenuBar();
        JMenu menuSesion = new JMenu("Sesion");
        itemCerrarSesion = new JMenuItem("Cerrar sesion");
        itemSalir = new JMenuItem("Salir");
        itemCerrarSesion.addActionListener(this);
        itemSalir.addActionListener(this);
        menuSesion.add(itemCerrarSesion);
        menuSesion.addSeparator();
        menuSesion.add(itemSalir);
        barra.add(menuSesion);
        setJMenuBar(barra);

        // Encabezado con el usuario y su rol
        JLabel saludo = new JLabel("Bienvenido(a), " + actual.getNombre() + " " + actual.getApellido(),
                SwingConstants.LEFT);
        saludo.setFont(Ui.FUENTE_TITULO);
        saludo.setForeground(Color.WHITE);
        JLabel rol = new JLabel("Rol: " + actual.getRol(), SwingConstants.LEFT);
        rol.setFont(Ui.FUENTE_NORMAL);
        rol.setForeground(Color.WHITE);

        JPanel textos = new JPanel(new GridLayout(2, 1));
        textos.setOpaque(false);
        textos.add(saludo);
        textos.add(rol);

        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(Ui.COLOR_PRINCIPAL);
        encabezado.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        encabezado.add(textos, BorderLayout.CENTER);

        // Un boton por cada opcion permitida para este rol
        String[] opciones = clinica.getOpcionesMenuActual();
        JPanel panelOpciones = new JPanel(new GridLayout(0, 2, 15, 15));
        panelOpciones.setBackground(Ui.COLOR_FONDO);
        panelOpciones.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        for (int i = 0; i < opciones.length; i++) {
            JButton boton = new JButton(opciones[i]);
            boton.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 15));
            boton.setPreferredSize(new Dimension(200, 80));
            boton.setActionCommand(opciones[i]);   // el texto de la opcion identifica el boton
            boton.addActionListener(this);
            panelOpciones.add(boton);
        }

        add(encabezado, BorderLayout.NORTH);
        add(panelOpciones, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();

        if (origen == itemCerrarSesion) {
            cerrarSesion();
        } else if (origen == itemSalir) {
            salir();
        } else {
            abrirModulo(e.getActionCommand());   // era uno de los botones de opcion
        }
    }

    /**
     * Abre el formulario de la opcion elegida. Antes vuelve a comprobar el permiso
     * (aunque el boton solo exista si el rol lo permite) como segunda barrera.
     */
    private void abrirModulo(String opcion) {
        String denegado = clinica.validarAcceso(opcion);
        if (denegado != null) {
            Ui.error(this, denegado);
            return;
        }

        switch (opcion) {
            case Empleado.opcionEmpleados:
                enConstruccion(opcion);   // new FrmEmpleados(clinica).setVisible(true);
                break;
            case Empleado.opcionServicios:
                enConstruccion(opcion);   // new FrmServicios(clinica).setVisible(true);
                break;
            case Empleado.opcionMedicamentos:
                enConstruccion(opcion);   // new FrmMedicamentos(clinica).setVisible(true);
                break;
            case Empleado.opcionReportes:
                enConstruccion(opcion);   // new FrmReportes(clinica).setVisible(true);
                break;
            case Empleado.opcionClientes:
                enConstruccion(opcion);   // new FrmClientes(clinica).setVisible(true);
                break;
            case Empleado.opcionMascotas:
                enConstruccion(opcion);   // new FrmMascotas(clinica).setVisible(true);
                break;
            case Empleado.opcionCitas:
                enConstruccion(opcion);   // new FrmCitas(clinica).setVisible(true);
                break;
            case Empleado.opcionDiagnosticos:
            case Empleado.opcionTratamientos:
            case Empleado.opcionFinalizar:
                enConstruccion(opcion);   // new FrmAtenciones(clinica).setVisible(true);
                break;
            default:
                Ui.error(this, "Opcion desconocida: " + opcion);
        }
    }

    private void enConstruccion(String opcion) {
        Ui.info(this, "El modulo '" + opcion + "' aun esta en construccion.");
    }

    private void cerrarSesion() {
        if (!Ui.confirmar(this, "Desea cerrar la sesion?")) return;
        clinica.logout();
        new Login(clinica).setVisible(true);
        dispose();
    }

    private void salir() {
        if (Ui.confirmar(this, "Desea salir del sistema?")) {
            clinica.logout();
            System.exit(0);
        }
    }
    
}
