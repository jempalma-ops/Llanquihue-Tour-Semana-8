package model;

/**
 * Clase que representa a un guía turístico.
 * Hereda el atributo nombre de RecursoAgencia e implementa Registrable.
 */
public class GuiaTuristico extends RecursoAgencia implements Registrable {

    // Atributos
    private String idioma;
    private String especialidad;

    // Constructor
    public GuiaTuristico(String nombre, String idioma, String especialidad) {
        super(nombre);
        this.idioma = idioma;
        this.especialidad = especialidad;
    }

    // Getters y Setters
    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    // Método que devuelve el resumen del guía
    @Override
    public String mostrarResumen() {
        return "[GUÍA TURÍSTICO] Nombre: " + getNombre()
                + " | Idioma: " + idioma
                + " | Especialidad: " + especialidad;
    }

    // Método para representar el objeto como texto
    @Override
    public String toString() {
        return mostrarResumen();
    }
}