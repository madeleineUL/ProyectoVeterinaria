/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utiles;

/**
 *
 * @author EQUIPO
 */
public class Validador {
    
    private Validador() { }

  
    public static boolean esVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }


    public static boolean hayVacios(String... textos) {
        for (int i = 0; i < textos.length; i++) {
            if (esVacio(textos[i])){
                return true;
            }
        }
        return false;
    }

    public static boolean dniValido(String dni) {
        return dni != null && dni.matches("\\d{8}");
    }

    public static boolean rucValido(String ruc) {
        return ruc != null && ruc.matches("\\d{11}");
    }

    public static boolean telefonoValido(String numtelefono) {
        return numtelefono != null && numtelefono.matches("\\d{9}|\\d{7}");
    }

    public static boolean correoValido(String correo) {

    if (correo == null || correo.isEmpty()) {
        return false;
    }

    int arroba = correo.indexOf("@");
    int punto = correo.lastIndexOf(".");

    if (arroba <= 0 || punto <= arroba + 1 || punto == correo.length() - 1) {
        return false;
    }

    return true;    }

    // ---------- Nombres ----------

    public static boolean soloLetras(String texto) {
        return !esVacio(texto) && texto.matches("[\\p{L} ]+");
    }

    // ---------- Credenciales ----------

    public static boolean usuarioValido(String usuario) {
        return usuario != null && usuario.matches("[A-Za-z0-9._]{4,20}");
    }

    public static boolean claveValida(String clave) {
        return clave != null && clave.length() >= 4 && !clave.contains(" ");
    }

    // ---------- Numeros ----------

    public static boolean decimalPositivo(String texto) {
        try {
            return Double.parseDouble(texto.trim()) > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean enteroNoNegativo(String texto) {
        try {
            return Integer.parseInt(texto.trim()) >= 0;
        } catch (Exception e) {
            return false;
        }
    }
    
     /** Fecha real con formato dd/MM/yyyy (puede ser pasada o futura; para vencimientos). */
    public static boolean fechaReal(String fecha) {
        if (fecha == null) return false;
        try {
            java.time.format.DateTimeFormatter formato = java.time.format.DateTimeFormatter
                    .ofPattern("dd/MM/uuuu")
                    .withResolverStyle(java.time.format.ResolverStyle.STRICT);
            java.time.LocalDate.parse(fecha.trim(), formato);
            return true;
        } catch (java.time.format.DateTimeParseException e) {
            return false;
        }
    }

     public static boolean fechaValida(String fecha) {
        if (fecha == null) return false;
        try {
            java.time.format.DateTimeFormatter formato = java.time.format.DateTimeFormatter
                    .ofPattern("dd/MM/uuuu")
                    .withResolverStyle(java.time.format.ResolverStyle.STRICT);
            java.time.LocalDate f = java.time.LocalDate.parse(fecha.trim(), formato);
            return !f.isAfter(java.time.LocalDate.now());
        } catch (java.time.format.DateTimeParseException e) {
            return false;
        }
    }

    public static String validarPersona(String dni, String nombres, String apellidos) {
        if (!dniValido(dni)){
            return "El DNI debe tener 8 digitos.";
        }
        if (!soloLetras(nombres)){
            return "Los nombres son obligatorios y solo pueden tener letras validas.";
        }
        if (!soloLetras(apellidos)){
            return "Los apellidos son obligatorios y solo pueden tener letras validas.";
        }
        return null;
    }

    public static String validarCliente(String dni, String nombres, String apellidos,
                                        String telefono, String correo, String direccion) {
        String error = validarPersona(dni, nombres, apellidos);
        if (error != null){
            return error;
        }
        if (!telefonoValido(telefono)){
            return "El telefono debe tener 9 digitos (celular) o 7 (fijo).";
        }
        if (!correoValido(correo)){
            return "El correo electronico no tiene un formato valido.";
        }
        if (esVacio(direccion)){
            return "La direccion es obligatoria.";
        }
        return null;
    }

    public static String validarEmpleado(String dni, String nombres, String apellidos,
                                         String usuario, String clave) {
        String error = validarPersona(dni, nombres, apellidos);
        if (error != null){
            return error;
        }
        if (!usuarioValido(usuario)){
            return "El usuario debe tener de 4 a 20 caracteres (letras, numeros, . o _).";
        }
        if (!claveValida(clave)){
            return "La contrasena debe tener al menos 4 caracteres y sin espacios.";
        }
        return null;
    } 
    
    public static String validarMascota(String codigo, String nombre, String raza, String sexo,
                                        String fechaNacimiento, double peso, String estado) {
        if (esVacio(codigo)){
            return "El codigo de la mascota es obligatorio.";
        }
        if (esVacio(nombre)){
            return "El nombre de la mascota es obligatorio.";
        }
        if (esVacio(raza)){
            return "La raza es obligatoria.";
        }
        if (sexo == null || !(sexo.equalsIgnoreCase("Macho") || sexo.equalsIgnoreCase("Hembra"))){
            return "El sexo debe ser Macho o Hembra.";
        }
        if (!fechaValida(fechaNacimiento)){
            return "La fecha de nacimiento debe tener formato dd/MM/yyyy y no ser futura.";
        }
        if (peso <= 0){
            return "El peso debe ser mayor que 0.";
        }
        if (esVacio(estado)){
            return "El estado es obligatorio.";
        }
        return null;
    }
    
    
       public static String validarMedicamento(String codigo, String nombre, int stock,
                                            double precioUnitario, String fechaVencimiento,
                                            double dosisPorKg) {
        if (esVacio(codigo)) return "El codigo del medicamento es obligatorio.";
        if (esVacio(nombre)) return "El nombre del medicamento es obligatorio.";
        if (stock < 0) return "El stock no puede ser negativo.";
        if (precioUnitario <= 0) return "El precio unitario debe ser mayor que 0.";
        if (!fechaReal(fechaVencimiento))
            return "La fecha de vencimiento debe tener formato dd/MM/yyyy y ser una fecha real.";
        if (dosisPorKg <= 0) return "La dosis por kilo debe ser mayor que 0.";
        return null;
    }
       
      public static String validarServicio(String codigo, String nombre,
                                         double precioBase, int duracionEstimada) {
        if (esVacio(codigo)) return "El codigo del servicio es obligatorio.";
        if (esVacio(nombre)) return "El nombre del servicio es obligatorio.";
        if (precioBase <= 0) return "El precio base debe ser mayor que 0.";
        if (duracionEstimada <= 0) return "La duracion estimada debe ser mayor que 0 minutos.";
        return null;
    }
    
    
}
