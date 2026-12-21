/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.lovera_cuba_limbert_ad_examen_ra3.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 *
 * @author limbert.lovcub
 */
public class HibernateUtil {

    private static final SessionFactory sessionFactory = crear(); // se crea UNA sola vez

    private static SessionFactory crear() {
        try {
            return new Configuration().configure().buildSessionFactory(); // lee hibernate.cfg.xml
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
