package model;

/**
 * Clase que representa los recursos de la agencia Llanquihue Tour.
 * Contiene el atributo común nombre, que será heredado por sus subclases.
 * Permite reutilizar información mediante la herencia.
 */
public class RecursoAgencia {

    // Atributo
    private String nombre;

    // Constructor
    public RecursoAgencia(String nombre) {
        this.nombre = nombre;
    }

    // Getter y Setter
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
