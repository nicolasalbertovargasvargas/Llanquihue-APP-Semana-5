package model;

/**
 * Clase que representa la ubicación geográfica de un guía turístico.
 *
 * **Se utiliza como relación de composición dentro de la clase Guia.
 * Cada guía TIENE UNA ubicación que indica la comuna y región donde
 * presta sus servicios.**
 *
 * @author Nicolás Vargas
 * 
 */
public class Ubicacion {

    // 1.0 Atributos privados de la clase Ubicacion
    /** 1.1 Comuna donde opera el guía */
    private String comuna;

    /** 1.2 Región donde opera el guía */
    private String region;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param comuna Comuna de operación
     * @param region Región de operación
     */
    public Ubicacion(String comuna, String region) {
        // 2.1.1 Asignar comuna
        this.comuna = comuna;
        // 2.1.2 Asignar región
        this.region = region;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     * Inicializa los atributos con valores vacíos.
     */
    public Ubicacion() {
        // 2.2.1 Valores por defecto
        this.comuna = "";
        this.region = "";
    }

    // =========================================================
    // 3.0 Getters
    // =========================================================

    /**
     * 3.1 Retorna la comuna.
     *
     * @return Comuna de operación
     */
    public String getComuna() {
        return comuna;
    }

    /**
     * 3.2 Retorna la región.
     *
     * @return Región de operación
     */
    public String getRegion() {
        return region;
    }

    // =========================================================
    // 4.0 Setters
    // =========================================================

    /**
     * 4.1 Establece la comuna.
     *
     * @param comuna Comuna de operación
     */
    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    /**
     * 4.2 Establece la región.
     *
     * @param region Región de operación
     */
    public void setRegion(String region) {
        this.region = region;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible de la ubicación.
     *
     * @return Cadena con comuna y región
     */
    @Override
    public String toString() {
        // 5.1.1 Formato: Comuna, Región
        return comuna + ", " + region;
    }
}
