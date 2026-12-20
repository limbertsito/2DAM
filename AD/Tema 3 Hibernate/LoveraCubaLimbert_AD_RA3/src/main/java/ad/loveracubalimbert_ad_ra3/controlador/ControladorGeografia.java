/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ad.loveracubalimbert_ad_ra3.controlador;
import ad.loveracubalimbert_ad_ra3.dao.GeografiaDAO;
import ad.loveracubalimbert_ad_ra3.modelo.Ciudad;
import ad.loveracubalimbert_ad_ra3.modelo.Pueblo;
import ad.loveracubalimbert_ad_ra3.util.HibernateUtil;
import ad.loveracubalimbert_ad_ra3.vista.VistaGeografia;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author limbe
 */
public class ControladorGeografia {
    
    // El Controlador solo guarda referencias al DAO y a la Vista
    private final GeografiaDAO dao;
    private final VistaGeografia vista;

    // Constructor donde recibe las instancias ya creadas
    public ControladorGeografia(GeografiaDAO dao, VistaGeografia vista) {
        this.dao = dao;
        this.vista = vista;
    }
    
    /**
     * Bucle principal que mantiene el menú activo hasta que el usuario elige Salir (opción 5).
     */
    public void iniciar() {
        int opcion;
        do {
            // 1. Pedimos a la Vista que pinte el menú y nos devuelva el entero seleccionado
            opcion = vista.mostrarMenu();

            switch (opcion) {
                case 1 -> {
                    // OPCIÓN 1: Insertar entidad 1 (Ciudad)
                    // La Vista pide los campos por teclado y construye el objeto Ciudad
                    Ciudad c = vista.pedirDatosCiudad();
                    
                    // El DAO ejecuta la transacción (begin -> persist -> commit)
                    if (dao.insertarCiudad(c)) {
                        vista.mostrarMensaje("Ciudad insertada correctamente.");
                    } else {
                        vista.mostrarMensaje(" No se pudo insertar la ciudad (posible duplicado de nombre o error en campos).");
                    }
                }
                case 2 -> {
                    // OPCIÓN 2: Insertar entidad 2 (Pueblo) en una ciudad existente
                    String nombreCiudad = vista.pedirNombreCiudad();
                    //pedimos los datos del pueblo para inssertar
                    Pueblo p = vista.pedirDatosPueblo();
                    
                    // El DAO busca la ciudad, asocia el pueblo y ejecuta la transacción
                    if (dao.insertarPueblo(nombreCiudad, p)) {
                        vista.mostrarMensaje(" Pueblo insertado correctamente.");
                    } else {
                        vista.mostrarMensaje("No se pudo insertar el pueblo (comprueba si existe la ciudad o si violó la unicidad de pueblo+ciudad).");
                    }
                }
                case 3 -> {
                    // OPCIÓN 3: Consultar todos los elementos de la Entidad 1
                    List<Ciudad> ciudades = dao.consultarCiudades();
                    vista.mostrarCiudades(ciudades);
                }
                case 4 -> {
                    // OPCIÓN 4: Consultar elementos de la Entidad 2 filtrados por Entidad 1
                    String nombreCiudad = vista.pedirNombreCiudad();
                    List<Pueblo> pueblos = dao.consultarPueblosDeCiudad(nombreCiudad);
                    vista.mostrarPueblos(pueblos, nombreCiudad);
                }
                case 5 -> {
                    // OPCIÓN 5: Salir y liberar recursos
                    // Requisito explícito del examen: cerrar la SessionFactory al salir
                    vista.mostrarMensaje("Cerrando la aplicación y liberando la SessionFactory...");
                    HibernateUtil.cerrar();
                }
                default -> vista.mostrarMensaje("Opción no válida. Inténtalo de nuevo.");
            }

        } while (opcion != 5); // Repite hasta seleccionar la opción 5
    }
}
