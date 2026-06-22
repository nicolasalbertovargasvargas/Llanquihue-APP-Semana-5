package app;

import model.Guia;
import service.GestorGuias;
import java.util.ArrayList;

/**
 * Clase principal del sistema LlanquihueTourApp.
 *
 * **Punto de entrada del programa. Carga los guías turísticos desde
 * el archivo guias.txt mediante GestorGuias, muestra la colección
 * completa, y aplica operaciones de búsqueda y filtrado para apoyar
 * la gestión administrativa de la agencia.**
 *
 * @author Nicolás Vargas
 * 
 */
public class Main {

    /**
     * Método principal que ejecuta el sistema.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("   GESTION DE GUIAS - LLANQUIHUE TOUR        ");
        System.out.println("==============================================\n");

        // ======================================================
        // 1.0 Crear el gestor y cargar los datos desde el archivo
        // ======================================================

        // 1.1 Crear instancia del servicio GestorGuias
        GestorGuias gestor = new GestorGuias();

        // 1.2 Cargar los guías desde el archivo resources/guias.txt
        gestor.cargarDesdeArchivo("resources/guias.txt");

        // ======================================================
        // 2.0 Recorrido: mostrar todos los guías cargados
        // ======================================================
        System.out.println("--- LISTADO COMPLETO DE GUIAS ---");
        gestor.mostrarTodos();

        // ======================================================
        // 3.0 Busqueda: buscar un guía específico por RUT
        // ======================================================
        System.out.println("\n--- BUSQUEDA POR RUT ---");

        // 3.1 Definir el RUT a buscar
        String rutBuscado = "16543210-K";

        // 3.2 Ejecutar la búsqueda
        Guia encontrado = gestor.buscarPorRut(rutBuscado);

        // 3.3 Mostrar el resultado de la búsqueda
        if (encontrado != null) {
            System.out.println("Guia encontrado: " + encontrado);
        } else {
            System.out.println("No se encontro un guia con RUT: " + rutBuscado);
        }

        // ======================================================
        // 4.0 Filtrado por especialidad: guías Gastronomicos
        // ======================================================
        System.out.println("\n--- GUIAS ESPECIALIDAD GASTRONOMICO ---");

        // 4.1 Obtener la lista filtrada
        ArrayList<Guia> gastronomicos = gestor.filtrarPorEspecialidad("Gastronomico");

        // 4.2 Mostrar los resultados filtrados
        for (Guia g : gastronomicos) {
            System.out.println(g);
        }

        // ======================================================
        // 5.0 Filtrado por experiencia: más de 5 años
        // ======================================================
        System.out.println("\n--- GUIAS CON MAS DE 5 ANIOS DE EXPERIENCIA ---");

        // 5.1 Obtener la lista filtrada
        ArrayList<Guia> experimentados = gestor.filtrarPorExperiencia(5);

        // 5.2 Mostrar los resultados filtrados
        for (Guia g : experimentados) {
            System.out.println(g);
        }

        System.out.println("\n==============================================");
        System.out.println("   FIN DEL SISTEMA                           ");
        System.out.println("==============================================");
    }
}
