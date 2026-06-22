package util;

/**
 * Clase utilitaria que centraliza las validaciones básicas usadas
 * en el sistema de gestión de Llanquihue Tour.
 *
 * **Aplica manejo de excepciones con try-catch para evitar que el
 * programa se detenga ante datos mal formados provenientes del
 * archivo externo.**
 *
 * @author Nicolás Vargas
 * 
 */
public class Validador {

    // =========================================================
    // 1.0 Validación de RUT
    // =========================================================

    /**
     * 1.1 Valida que el RUT tenga el formato chileno correcto.
     *
     * **Formato aceptado: 7 u 8 dígitos, guion y dígito verificador
     * (número del 0 al 9 o letra K mayúscula).**
     *
     * @param rut RUT a validar
     * @return true si el formato es válido, false si no
     */
    public static boolean validarRut(String rut) {
        // 1.1.1 Verificar que el dato no sea nulo antes de aplicar regex
        if (rut == null) {
            return false;
        }
        // 1.1.2 Verificar formato con expresión regular
        return rut.matches("[0-9]{7,8}-[0-9K]");
    }

    // =========================================================
    // 2.0 Validación y conversión segura de años de experiencia
    // =========================================================

    /**
     * 2.1 Convierte un texto a número entero de forma segura.
     *
     * **Usa try-catch para capturar errores de formato (NumberFormatException)
     * que pueden ocurrir si el archivo .txt contiene datos corruptos.**
     *
     * @param texto Texto a convertir (años de experiencia)
     * @return Valor entero convertido, o 0 si el texto no es válido
     */
    public static int parsearEntero(String texto) {
        // 2.1.1 Intentar convertir el texto a entero
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            // 2.1.2 Capturar error si el texto no es un número válido
            System.out.println("Valor numerico invalido: '" + texto + "' → se asigna 0.");
            return 0;
        }
    }

    // =========================================================
    // 3.0 Validación de campos de texto vacíos
    // =========================================================

    /**
     * 3.1 Verifica que un campo de texto no sea nulo ni esté vacío.
     *
     * @param texto Texto a validar
     * @return true si el texto tiene contenido válido, false si no
     */
    public static boolean noEsVacio(String texto) {
        // 3.1.1 Verificar nulidad y contenido
        return texto != null && !texto.trim().isEmpty();
    }
}
