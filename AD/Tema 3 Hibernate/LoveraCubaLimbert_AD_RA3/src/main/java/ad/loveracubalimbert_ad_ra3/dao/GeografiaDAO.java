     /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.loveracubalimbert_ad_ra3.dao;

import ad.loveracubalimbert_ad_ra3.modelo.Ciudad;
import ad.loveracubalimbert_ad_ra3.modelo.Pueblo;
import ad.loveracubalimbert_ad_ra3.util.HibernateUtil;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author limbe
 */
public class GeografiaDAO {

    //Insertar una ciudad pidiendo sus datos por teclado
    //Sse usara en el controlador para insertar despue de pedir los datos
    public boolean insertarCiudad(Ciudad c) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction(); // 1. Iniciamos la transacción
            s.persist(c);              // 2. Le decimos a Hibernate que prepare la inserción
            tx.commit();               // 3. Confirmamos y guardamos en MySQL
            return true;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();         // 4. Si salta un error, deshacemos los cambios
            }
            System.out.println("Error al insertar ciudad: " + e.getMessage());
            return false;
        }
    }

    // Buscar una ciudad por nombre
    public Ciudad buscarCiudadPorNombre(String nombre) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Ciudad c WHERE c.nombre = :nombre", Ciudad.class)
                    .setParameter("nombre", nombre)
                    .uniqueResult(); // Devuelve 1 único objeto (o null si no existe)
        }
    }

    // Consultar todas las ciudades
    public List<Ciudad> consultarCiudades() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Ciudad c ORDER BY c.nombre", Ciudad.class).list(); // Devuelve una lista
        }
    }

    //Insertar un pueblo en una ciudad existente, que se indicará por su nombre.
    // nombre del padre y el objeto hijo
    public boolean insertarPueblo(String nombreCiudad, Pueblo p) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();

            // 1. Buscamos la ciudad por nombre dentro de esta misma sesión
            //Aqui cambiaremos el objetop por el que nos pidan
            Ciudad c = s.createQuery("FROM Ciudad c WHERE c.nombre = :nombre", Ciudad.class)
                    .setParameter("nombre", nombreCiudad)
                    .uniqueResult();

            //Colmprobamos que el objeto existe
            if (c == null) {
                System.out.println("Error: No existe la ciudad '" + nombreCiudad + "'");
                tx.rollback();
                return false;
            }

            // 2. Asociamos el pueblo a la ciudad
            c.addPueblo(p);//IMPORTANTE EL METODO AUXIALIAR

            // 3. Persistimos el pueblo
            s.persist(p);
            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback(); // Salta si viola la restricción única (nombre + ciudad_id)
            }
            System.out.println("Error al insertar pueblo: " + e.getMessage());
            return false;
        }
    }

    //Consultar los pueblos de una ciudad introducida por el usuario
    public List<Pueblo> consultarPueblosDeCiudad(String nombreCiudad) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                    //se usa ciudad porque es como se llama el atributo en java en sql es ciudad_id
                    "FROM Pueblo p WHERE p.ciudad.nombre = :nombre ORDER BY p.nombre",
                    Pueblo.class)
                    .setParameter("nombre", nombreCiudad)
                    .list();
        }
    }
}
