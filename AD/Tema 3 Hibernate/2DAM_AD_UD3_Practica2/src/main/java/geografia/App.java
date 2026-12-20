/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package geografia;

import geografia.controlador.ControladorGeografia;
import geografia.dao.CiudadDAO;
import geografia.util.HibernateUtil;
import geografia.vista.VistaGeografia;

/**
 *
 * @author limbe
 */
public class App {

    public static void main(String[] args) {

        // Al solicitar la SessionFactory, Hibernate lee el hibernate.cfg.xml
        // y ejecuta el create para generar las tablas en MySQL
//        HibernateUtil.getSessionFactory();
//        System.out.println("Tablas creadas con éxitoe");
//        HibernateUtil.cerrar();

        // 1   .-Instanciamos las capas MVC
        CiudadDAO dao = new CiudadDAO();
        VistaGeografia vista = new VistaGeografia();
        ControladorGeografia controlador = new ControladorGeografia(dao, vista);

        // 2   .-Arrancamos la aplicacion
        controlador.iniciar();

        // 3   .-Al salir del bucle, cerramos la SessionFactory de Hibernate
        HibernateUtil.cerrar();
    }
}
