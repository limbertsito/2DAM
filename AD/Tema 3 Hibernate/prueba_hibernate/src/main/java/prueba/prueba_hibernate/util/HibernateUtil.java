/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba.prueba_hibernate.util;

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

    /**
     * La fábrica: lee la configuración, comprueba los mapeos y prepara las
     * conexiones. Crearla es lento.
     *
     * @return
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    /**
     * Una conversación con la base de datos: guardar, leer, modificar y borrar
     * objetos. Es ligera.
     *
     */
    public static void cerrar() {
        sessionFactory.close();
    }
}
