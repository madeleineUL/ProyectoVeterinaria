package proyectoveterinaria;

import javax.swing.SwingUtilities;
import vistaGUI.Login;
import vistaGUI.Ui;

/**
 * Punto de entrada del sistema: abre la ventana de inicio de sesion.
 * @author EQUIPO
 */
public class ProyectoVeterinaria {

    public static void main(String[] args) {
        Ui.aplicarAspecto();
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ClinicaVeterinaria clinica = new ClinicaVeterinaria();
                new Login(clinica).setVisible(true);
            }
        });
    }
}
