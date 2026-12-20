/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.catalogo.util;

import java.util.Scanner;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 *
 * @author limbe
 */
public class HibernateUtil {

    private static SessionFactory fabrica;

    private HibernateUtil() {
    }

    public static synchronized SessionFactory getSessionFactory() {
        if (fabrica == null) {
            fabrica = new Configuration().configure().buildSessionFactory();
        }
        return fabrica;
    }

    public static synchronized void cerrar() {
        if (fabrica != null && !fabrica.isClosed()) {
            fabrica.close();
        }
        fabrica = null;
    }
}
