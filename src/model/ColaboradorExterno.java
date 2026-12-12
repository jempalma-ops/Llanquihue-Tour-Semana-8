package model;

/**
 * Clase que representa a un colaborador externo de Llanquihue Tour.
 * Hereda el atributo nombre de RecursoAgencia e implementa Registrable.
 */
public class ColaboradorExterno extends RecursoAgencia implements Registrable {

    // Atributos
    private String servicio;
    private String empresa;

    // Constructor
    public ColaboradorExterno(String nombre, String servicio, String empresa) {
        super(nombre);
        this.servicio = servicio;
        this.empresa = empresa;
    }

    // Getters y Setters
    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    // Método que devuelve el resumen del colaborador
    @Override
    public String mostrarResumen() {
        return "[COLABORADOR EXTERNO] Nombre: " + getNombre()
                + " | Servicio: " + servicio
                + " | Empresa: " + empresa;
    }

    // Método para representar el objeto como texto
    @Override
    public String toString() {
        return mostrarResumen();
    }
}