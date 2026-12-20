/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package geografia.controlador;
import geografia.dao.CiudadDAO;
import geografia.modelo.Ciudad;
import geografia.modelo.Pueblo;
import geografia.vista.VistaGeografia;
import java.util.List;

public class ControladorGeografia {

    private CiudadDAO dao;
    private VistaGeografia vista;

    // El controlador recibe el DAO y la Vista creados previamente
    public ControladorGeografia(CiudadDAO dao, VistaGeografia vista) {
        this.dao = dao;
        this.vista = vista;
    }

    // Metodo principal que gestiona el bucle del menu
    public void iniciar() {
        int opcion = -1;

        do {
            opcion = vista.mostrarMenu();

            switch (opcion) {
                case 1 -> insertarCiudad();
                case 2 -> insertarPueblo();
                case 3 -> consultarCiudades();
                case 4 -> consultarPueblos();
                case 0 -> vista.mostrarMensaje("Saliendo de la aplicacion...");
                default -> vista.mostrarMensaje("Opcion invalida. Intente de nuevo.");
            }

        } while (opcion != 0);
    }

    // Opcion 1: Pide datos de la ciudad a la vista y llama al DAO para guardar
    private void insertarCiudad() {
        try {
            Ciudad c = vista.pedirDatosCiudad();
            dao.insertarCiudad(c);
        } catch (Exception e) {
            vista.mostrarMensaje("Error al introducir los datos de la ciudad: " + e.getMessage());
        }
    }

    // Opcion 2: Pide nombre de ciudad y datos del pueblo, y llama al DAO
    private void insertarPueblo() {
        try {
            String nombreCiudad = vista.pedirNombreCiudad();
            Pueblo p = vista.pedirDatosPueblo();
            dao.insertarPuebloEnCiudad(nombreCiudad, p);
        } catch (Exception e) {
            vista.mostrarMensaje("Error al introducir los datos del pueblo: " + e.getMessage());
        }
    }

    // Opcion 3: Solicita al DAO todas las ciudades y las pasa a la vista para mostrarlas
    private void consultarCiudades() {
        List<Ciudad> lista = dao.listarCiudades();
        vista.mostrarCiudades(lista);
    }

    // Opcion 4: Pide la ciudad por teclado, obtiene sus pueblos del DAO y los muestra
    private void consultarPueblos() {
        String nombreCiudad = vista.pedirNombreCiudad();
        List<Pueblo> lista = dao.consultarPueblosDeCiudad(nombreCiudad);
        vista.mostrarPueblos(lista, nombreCiudad);
    }
}