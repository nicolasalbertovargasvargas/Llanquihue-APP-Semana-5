package model;

import util.Validador;

/**
 * Clase que representa a un guía turístico vinculado a Llanquihue Tour.
 *
 * **Compone la clase Ubicacion (un guía TIENE UNA ubicación) y aplica
 * validación del RUT mediante la clase util.Validador al momento de
 * asignar el atributo, evitando registros con datos incorrectos.**
 *
 * @author Nicolás Vargas
 * 
 */
public class Guia {

    // 1.0 Atributos privados de la clase Guia
    /** 1.1 Nombre completo del guía */
    private String nombre;

    /** 1.2 RUT del guía */
    private String rut;

    /** 1.3 Especialidad turística (Gastronomico, Lacustre, Cultural, Naturaleza) */
    private String especialidad;

    /** 1.4 Años de experiencia como guía */
    private int experiencia;

    /**
     * 1.5 Ubicación donde opera el guía (composición con la clase Ubicacion).
     * Un Guia TIENE UNA Ubicacion → relación de composición.
     */
    private Ubicacion ubicacion;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Valida el RUT antes de asignarlo, usando util.Validador.
     *
     * @param nombre       Nombre completo
     * @param rut          RUT del guía
     * @param especialidad Especialidad turística
     * @param experiencia  Años de experiencia
     * @param ubicacion    Objeto Ubicacion con comuna y región
     */
    public Guia(String nombre, String rut, String especialidad,
               int experiencia, Ubicacion ubicacion) {
        // 2.1.1 Asignar nombre
        this.nombre = nombre;
        // 2.1.2 Asignar RUT con validación
        if (Validador.validarRut(rut)) {
            this.rut = rut;
        } else {
            System.out.println("RUT invalido: " + rut + " → se asigna vacio.");
            this.rut = "";
        }
        // 2.1.3 Asignar especialidad
        this.especialidad = especialidad;
        // 2.1.4 Asignar experiencia
        this.experiencia = experiencia;
        // 2.1.5 Asignar ubicación (composición)
        this.ubicacion = ubicacion;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     * Inicializa todos los atributos con valores vacíos o en cero.
     */
    public Guia() {
        // 2.2.1 Valores por defecto
        this.nombre = "";
        this.rut = "";
        this.especialidad = "";
        this.experiencia = 0;
        this.ubicacion = new Ubicacion();
    }

    // =========================================================
    // 3.0 Getters
    // =========================================================

    /**
     * 3.1 Retorna el nombre del guía.
     *
     * @return Nombre completo
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * 3.2 Retorna el RUT del guía.
     *
     * @return RUT
     */
    public String getRut() {
        return rut;
    }

    /**
     * 3.3 Retorna la especialidad del guía.
     *
     * @return Especialidad turística
     */
    public String getEspecialidad() {
        return especialidad;
    }

    /**
     * 3.4 Retorna los años de experiencia del guía.
     *
     * @return Años de experiencia
     */
    public int getExperiencia() {
        return experiencia;
    }

    /**
     * 3.5 Retorna la ubicación del guía.
     *
     * @return Objeto Ubicacion
     */
    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    // =========================================================
    // 4.0 Setters
    // =========================================================

    /**
     * 4.1 Establece el nombre del guía.
     *
     * @param nombre Nombre completo
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * 4.2 Establece el RUT del guía.
     * Valida el formato antes de asignar.
     *
     * @param rut RUT
     */
    public void setRut(String rut) {
        // 4.2.1 Validar formato antes de asignar
        if (Validador.validarRut(rut)) {
            this.rut = rut;
        } else {
            System.out.println("RUT invalido: " + rut + " → se asigna vacio.");
            this.rut = "";
        }
    }

    /**
     * 4.3 Establece la especialidad del guía.
     *
     * @param especialidad Especialidad turística
     */
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    /**
     * 4.4 Establece los años de experiencia del guía.
     *
     * @param experiencia Años de experiencia
     */
    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    /**
     * 4.5 Establece la ubicación del guía.
     *
     * @param ubicacion Objeto Ubicacion
     */
    public void setUbicacion(Ubicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible del guía.
     *
     * @return Cadena con todos los datos del guía formateados
     */
    @Override
    public String toString() {
        // 5.1.1 Formato con todos los campos, incluida la ubicación compuesta
        return "Guia: " + nombre
             + " | RUT: " + rut
             + " | Especialidad: " + especialidad
             + " | Experiencia: " + experiencia + " años"
             + " | Ubicacion: " + ubicacion;
    }
}
