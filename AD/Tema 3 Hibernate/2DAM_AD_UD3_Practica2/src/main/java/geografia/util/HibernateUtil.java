/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geografia.util;


import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
/**
 *
 * @author limbe
 */
public class HibernateUtil {

    // Se crea UNA sola fábrica de sesiones para toda la aplicación
    private static final SessionFactory sessionFactory = crear();

    private static SessionFactory crear() {
        try {
            // Lee el archivo hibernate.cfg.xml de src/main/resources
            return new Configuration().configure().buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Error al crear la SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void cerrar() {
        sessionFactory.close();
    }
}
