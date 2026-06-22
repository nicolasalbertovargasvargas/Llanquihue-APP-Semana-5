package service;

import model.Guia;
import model.Ubicacion;
import util.Validador;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Clase de servicio encargada de gestionar la colección de guías
 * turísticos de Llanquihue Tour.
 *
 * **Lee el archivo guias.txt, construye objetos Guia (que a su vez
 * componen un objeto Ubicacion), los almacena en un ArrayList, y
 * ofrece operaciones de recorrido, búsqueda y filtrado sobre la
 * colección.**
 *
 * @author Nicolás Vargas
 * 
 */
public class GestorGuias {

    // 1.0 Atributo privado: colección de guías
    /** 1.1 Lista dinámica que almacena los objetos Guia */
    private ArrayList<Guia> guias;

    // =========================================================
    // 2.0 Constructor
    // =========================================================

    /**
     * 2.1 Constructor de GestorGuias.
     * Inicializa la colección vacía.
     */
    public GestorGuias() {
        // 2.1.1 Crear el ArrayList vacío
        this.guias = new ArrayList<>();
    }

    // =========================================================
    // 3.0 Carga de datos desde archivo
    // =========================================================

    /**
     * 3.1 Lee el archivo de guías indicado y carga los objetos Guia
     * en la colección interna.
     *
     * **Cada línea del archivo debe tener el formato:
     * nombre;rut;especialidad;experiencia;comuna;region**
     *
     * **Usa try-catch para manejar errores de lectura del archivo
     * (IOException) y errores de conversión numérica, evitando que
     * el programa se detenga ante datos corruptos.**
     *
     * @param rutaArchivo Ruta del archivo .txt a leer
     */
    public void cargarDesdeArchivo(String rutaArchivo) {

        // 3.1.1 Intentar abrir y leer el archivo línea por línea
        try (BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            // 3.1.2 Leer cada línea hasta el final del archivo
            while ((linea = lector.readLine()) != null) {

                // 3.1.3 Ignorar líneas vacías
                if (linea.trim().isEmpty()) {
                    continue;
                }

                // 3.1.4 Separar los datos de la línea usando ";"
                String[] datos = linea.split(";");

                // 3.1.5 Verificar que la línea tenga los 6 campos esperados
                if (datos.length == 6) {

                    // 3.1.6 Extraer y validar cada dato
                    String nombre = datos[0];
                    String rut = datos[1];
                    String especialidad = datos[2];
                    int experiencia = Validador.parsearEntero(datos[3]);
                    String comuna = datos[4];
                    String region = datos[5];

                    // 3.1.7 Crear el objeto Ubicacion (composición)
                    Ubicacion ubicacion = new Ubicacion(comuna, region);

                    // 3.1.8 Crear el objeto Guia con los datos leídos
                    Guia guia = new Guia(nombre, rut, especialidad, experiencia, ubicacion);

                    // 3.1.9 Agregar el objeto a la colección
                    guias.add(guia);
                } else {
                    // 3.1.10 Avisar si una línea no tiene el formato correcto
                    System.out.println("Linea con formato invalido: " + linea);
                }
            }

        } catch (IOException e) {
            // 3.1.11 Capturar error si el archivo no existe o no se puede leer
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    // =========================================================
    // 4.0 Recorrido de la colección
    // =========================================================

    /**
     * 4.1 Muestra por consola todos los guías almacenados en la colección.
     */
    public void mostrarTodos() {
        // 4.1.1 Recorrer la lista con un for-each
        for (Guia g : guias) {
            // 4.1.2 toString() se llama automáticamente al usar println()
            System.out.println(g);
        }
    }

    // =========================================================
    // 5.0 Búsqueda por RUT
    // =========================================================

    /**
     * 5.1 Busca un guía dentro de la colección a partir de su RUT.
     *
     * @param rut RUT del guía a buscar
     * @return Objeto Guia encontrado, o null si no existe
     */
    public Guia buscarPorRut(String rut) {
        // 5.1.1 Recorrer la lista comparando el RUT
        for (Guia g : guias) {
            if (g.getRut().equalsIgnoreCase(rut)) {
                // 5.1.2 Retornar el guía si coincide
                return g;
            }
        }
        // 5.1.3 Retornar null si no se encontró
        return null;
    }

    // =========================================================
    // 6.0 Filtrado por especialidad
    // =========================================================

    /**
     * 6.1 Filtra los guías de la colección según su especialidad.
     *
     * @param especialidad Especialidad a filtrar
     * @return Lista de guías que coinciden con la especialidad indicada
     */
    public ArrayList<Guia> filtrarPorEspecialidad(String especialidad) {
        // 6.1.1 Crear lista para almacenar los resultados filtrados
        ArrayList<Guia> resultado = new ArrayList<>();

        // 6.1.2 Recorrer la colección comparando especialidad
        for (Guia g : guias) {
            if (g.getEspecialidad().equalsIgnoreCase(especialidad)) {
                resultado.add(g);
            }
        }
        // 6.1.3 Retornar la lista filtrada
        return resultado;
    }

    // =========================================================
    // 7.0 Filtrado por experiencia mínima
    // =========================================================

    /**
     * 7.1 Filtra los guías con años de experiencia mayores al mínimo indicado.
     *
     * @param minimoAnios Años mínimos de experiencia
     * @return Lista de guías que superan la experiencia mínima
     */
    public ArrayList<Guia> filtrarPorExperiencia(int minimoAnios) {
        // 7.1.1 Crear lista para almacenar los resultados filtrados
        ArrayList<Guia> resultado = new ArrayList<>();

        // 7.1.2 Recorrer la colección comparando experiencia
        for (Guia g : guias) {
            if (g.getExperiencia() > minimoAnios) {
                resultado.add(g);
            }
        }
        // 7.1.3 Retornar la lista filtrada
        return resultado;
    }

    // =========================================================
    // 8.0 Getter de la colección completa
    // =========================================================

    /**
     * 8.1 Retorna la colección completa de guías.
     *
     * @return ArrayList con todos los objetos Guia
     */
    public ArrayList<Guia> getGuias() {
        return guias;
    }
}
