package model;

/**
 * Clase que representa un vehículo de Llanquihue Tour.
 * Hereda el atributo nombre de RecursoAgencia e implementa Registrable.
 */
public class Vehiculo extends RecursoAgencia implements Registrable {

    // Atributos
    private String patente;
    private String modelo;

    // Constructor
    public Vehiculo(String patente, String modelo) {
        super(modelo); //Llamo al constructor de la clase padre
        this.patente = patente;
        this.modelo = modelo;
    }

    // Getters y Setters
    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    // Método que devuelve el resumen del vehículo
    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] Modelo: " + modelo
                + " | Patente: " + patente;
    }

    // Método para representar el objeto como texto
    @Override
    public String toString() {
        return mostrarResumen();
    }
}