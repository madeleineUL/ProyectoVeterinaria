package proyectoveterinaria.RF05;

import proyectoveterinaria.RF04.Servicio;
import proyectovteterinaria.RF05.Cita;

public class MainRF05 {

    static int total = 0;
    static int exitosas = 0;

    public static void titulo(String texto) {
        System.out.println("\n========== " + texto + " ==========");
    }

    public static void verificar(String descripcion, boolean resultado) {
        total++;

        if (resultado) {
            exitosas++;
            System.out.println("[OK] " + descripcion);
        } else {
            System.out.println("[FALLO] " + descripcion);
        }
    }

    public static void main(String[] args) {

        Servicio servicio = new Servicio("S01", "Consulta", 50.0, 30);

        Cita cita1 = new Cita(
            1, null, null, "29/11/2026", "10:00", servicio
        );

        titulo("RF05 - GESTION DE CITAS");

        // 1. Estado inicial
        verificar(
            "La cita se registra con estado Programada",
            cita1.getEstado().equals(Cita.estadoProgramada)
        );

        // 2. Cambios de estado
        verificar(
            "Permite cambiar de Programada a En Atencion",
            cita1.cambiarEstado(Cita.estadoEnAtencion)
        );

        verificar(
            "Permite cambiar de En Atencion a Finalizada",
            cita1.cambiarEstado(Cita.estadoFinalizada)
        );

        verificar(
            "No permite modificar una cita finalizada",
            !cita1.cambiarEstado(Cita.estadoProgramada)
        );

        // 3. Validaciones de estado
        Cita cita2 = new Cita(
            2, null, null, "29/11/2026", "11:00", servicio
        );

        verificar(
            "No permite pasar directamente de Programada a Finalizada",
            !cita2.cambiarEstado(Cita.estadoFinalizada)
        );

        verificar(
            "No permite cambiar el estado a null",
            !cita2.cambiarEstado(null)
        );

        verificar(
            "Permite cancelar una cita programada",
            cita2.cancelar()
        );

        verificar(
            "No permite modificar una cita cancelada",
            !cita2.cambiarEstado(Cita.estadoEnAtencion)
        );

        // 4. Calculo de horarios
        verificar(
            "Calcula correctamente la hora de inicio",
            cita2.getInicioEnMinutos() == 660
        );

        Cita cita3 = new Cita(
            3, null, null, "29/11/2026", "10:00", servicio
        );

        verificar(
            "Calcula correctamente la hora de finalizacion",
            cita3.getFinEnMinutos() == 630
        );

        // 5. Cruce de horarios
        Cita cita4 = new Cita(
            4, null, null, "29/11/2026", "10:20", servicio
        );

        Cita cita5 = new Cita(
            5, null, null, "29/11/2026", "10:30", servicio
        );

        verificar(
            "Detecta citas con horarios cruzados",
            cita3.seCruzaEnHorario(cita4)
        );

        verificar(
            "No detecta cruce cuando las citas no coinciden",
            !cita3.seCruzaEnHorario(cita5)
        );

        // Cita que SI se cruzaria (10:10) pero esta cancelada
        Cita cita6 = new Cita(
            6, null, null, "29/11/2026", "10:10", servicio
        );
        cita6.cancelar();

        verificar(
            "No considera cruces con citas canceladas",
            !cita3.seCruzaEnHorario(cita6) && !cita6.seCruzaEnHorario(cita3)
        );

        // 6. Resultado final
        titulo("RESULTADO DE LAS PRUEBAS");

        System.out.println("Pruebas realizadas: " + total);
        System.out.println("Pruebas exitosas: " + exitosas);
        System.out.println("Pruebas fallidas: " + (total - exitosas));
    }
}
