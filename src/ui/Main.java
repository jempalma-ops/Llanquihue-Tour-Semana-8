package ui;

import data.GestorEntidades;
import data.GestorServicios;
import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;
import model.ServicioTuristico;
import javax.swing.JOptionPane;

/**
 * Clase principal del sistema Llanquihue Tour.
 * Permite registrar entidades y visualizar los servicios turísticos.
 */
public class Main {

    public static void main(String[] args) {

        // Creación de los gestores
        GestorEntidades gestor = new GestorEntidades();
        GestorServicios gestorServicios = new GestorServicios();

        boolean salir = false;

        // Menú principal del sistema
        while (!salir) {

            String menu = "SISTEMA DE GESTIÓN - LLANQUIHUE TOUR\n"
                    + "=============================\n"
                    + "Inserte en recuadro una de las siguientes opciones:\n\n"
                    + "1. Registrar guía turístico\n"
                    + "2. Registrar vehículo\n"
                    + "3. Registrar colaborador externo\n"
                    + "4. Mostrar registros\n"
                    + "5. Mostrar servicios turísticos\n"
                    + "6. Salir"
                    + "\n\n"
                    + "Seleccione una opción:";

            String opcion = JOptionPane.showInputDialog(null, menu);

            if (opcion == null) {
                break;
            }

            switch (opcion) {

                case "1":
                    registrarGuia(gestor);
                    break;

                case "2":
                    registrarVehiculo(gestor);
                    break;

                case "3":
                    registrarColaborador(gestor);
                    break;

                case "4":
                    mostrarRegistros(gestor);
                    break;

                case "5":
                    mostrarServicios(gestorServicios);
                    break;

                case "6":
                    salir = true;
                    JOptionPane.showMessageDialog(null,
                            "Gracias por utilizar Llanquihue Tour.");
                    break;

                default:
                    JOptionPane.showMessageDialog(null,
                            "Opción no válida.");
            }
        }
    }

    // Método para registrar un guía turístico
    public static void registrarGuia(GestorEntidades gestor) {

        String nombre = JOptionPane.showInputDialog(
                "Ingrese nombre del guía:");

        if (nombre == null) return;

        String idioma = JOptionPane.showInputDialog(
                "Ingrese idioma:");

        if (idioma == null) return;

        String especialidad = JOptionPane.showInputDialog(
                "Ingrese especialidad:");

        if (especialidad == null) return;

        GuiaTuristico guia = new GuiaTuristico(
                nombre, idioma, especialidad);

        gestor.agregarEntidad(guia);

        JOptionPane.showMessageDialog(null,
                "Guía turístico registrado correctamente.");
    }

    // Método para registrar un vehículo
    public static void registrarVehiculo(GestorEntidades gestor) {

        String patente = JOptionPane.showInputDialog(
                "Ingrese patente del vehículo:");

        if (patente == null) return;

        String modelo = JOptionPane.showInputDialog(
                "Ingrese modelo del vehículo:");

        if (modelo == null) return;

        Vehiculo vehiculo = new Vehiculo(patente, modelo);

        gestor.agregarEntidad(vehiculo);

        JOptionPane.showMessageDialog(null,
                "Vehículo registrado correctamente.");
    }

    // Método para registrar un colaborador externo
    public static void registrarColaborador(GestorEntidades gestor) {

        String nombre = JOptionPane.showInputDialog(
                "Ingrese nombre del colaborador:");

        if (nombre == null) return;

        String servicio = JOptionPane.showInputDialog(
                "Ingrese servicio que ofrece:");

        if (servicio == null) return;

        String empresa = JOptionPane.showInputDialog(
                "Ingrese empresa:");

        if (empresa == null) return;

        ColaboradorExterno colaborador =
                new ColaboradorExterno(nombre, servicio, empresa);

        gestor.agregarEntidad(colaborador);

        JOptionPane.showMessageDialog(null,
                "Colaborador externo registrado correctamente.");
    }

    // Método para mostrar el resumen de las entidades
    public static void mostrarRegistros(GestorEntidades gestor) {

        if (gestor.getLista().isEmpty()) {

            JOptionPane.showMessageDialog(null,
                    "No existen registros para mostrar.");

            return;
        }

        JOptionPane.showMessageDialog(
                null,
                gestor.generarResumen(),
                "Llanquihue Tour - Resumen",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Método para mostrar los servicios turísticos
    public static void mostrarServicios(GestorServicios gestorServicios) {

        StringBuilder sb = new StringBuilder(
                "=== SERVICIOS TURÍSTICOS ===\n\n");

        for (ServicioTuristico servicio : gestorServicios.getListaServicios()) {
            sb.append(servicio.mostrarInformacion()).append("\n\n");
        }

        JOptionPane.showMessageDialog(
                null,
                sb.toString(),
                "Servicios turísticos",
                JOptionPane.INFORMATION_MESSAGE);
    }
}