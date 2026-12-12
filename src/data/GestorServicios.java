package data;

import model.ServicioTuristico;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;
import java.util.List;
import java.util.ArrayList;

/**
 * Clase encargada de gestionar los servicios turísticos
 * de la agencia Llanquihue Tour.
 */
public class GestorServicios {

    // Atributo
    private List<ServicioTuristico> listaServicios;

    // Constructor
    public GestorServicios() {
        this.listaServicios = new ArrayList<>(); // Inicializamos la lista de servicios
        cargarServiciosIniciales(); // Crear y agregar automáticmaente los servicios
    }

    // Método para cargar los servicios turísticos iniciales
    private void cargarServiciosIniciales() {

        listaServicios.add(new RutaGastronomica(
                "Sabores de Frutillar y Kuchen Tradicional", 4.5, 4));

        listaServicios.add(new PaseoLacustre(
                "Navegación Lago Todos los Santos", 3.0, "Catamarán"));

        listaServicios.add(new ExcursionCultural(
                "Circuito Colonización Alemana", 4.0, "Museo Colonial Alemán"));

        listaServicios.add(new RutaGastronomica(
                "Ruta del Salmón y Curanto en Angelmó", 5.0, 3));

        listaServicios.add(new PaseoLacustre(
                "Travesía Bahía de Puerto Varas", 1.5, "Lancha Techada"));
    }

    // Getter para obtener la lista de servicios
    public List<ServicioTuristico> getListaServicios() {
        return this.listaServicios;
    }

    // Método para mostrar los servicios turísticos por consola
    public void mostrarServicios() {
        for (ServicioTuristico servicio : listaServicios) {
            System.out.println(servicio.mostrarInformacion());
        }
    }
}