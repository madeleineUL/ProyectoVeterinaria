package proyectoveterinaria.RF04;

public class Servicio {

    private String codigo;
    private String nombre;
    private double precioBase;
    private int duracionEstimada;

    public Servicio(String codigo, String nombre, double precioBase, int duracionEstimada) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.duracionEstimada = duracionEstimada;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public int getDuracionEstimada() {
        return duracionEstimada;
    }
}
