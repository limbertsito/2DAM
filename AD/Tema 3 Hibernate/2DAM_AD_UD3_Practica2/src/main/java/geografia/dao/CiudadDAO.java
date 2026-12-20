/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package geografia.dao;
import geografia.modelo.Ciudad;
import geografia.modelo.Pueblo;
import geografia.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class CiudadDAO {

    // Opcion aa: Guardar una ciudad nueva en la base de datos
    public void insertarCiudad(Ciudad c) {
        // Abrimos una sesion de trabajo con Hibernate
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            // Iniciamos la transaccion para asegurar que se guarda todo o nada
            tx = s.beginTransaction();
            // persist guarda el objeto Ciudad en la tabla ciudad
            s.persist(c);
            // Confirmamos los cdambios para que se apliquen en MySQL
            tx.commit();
            System.out.println("Ciudad guardada correctamente.");
        } catch (Exception ex) {
            // Si ocurre cualquier error, deshacemos la operacion para no dejar datos a medias
            if (tx != null) tx.rollback();
            System.out.println("Error al guardar la ciudad: " + ex.getMessage());
        } finally {
            // Cerramos la sesion siempre, tanto si va bien como si falla
            s.close();
        }
    }

    // Opcion b: Guardar un pueblo asignandolo a una ciudad que ya existe
    public void insertarPuebloEnCiudad(String nombreCiudad, Pueblo p) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = s.beginTransaction();

            // Buscamsos la ciudad por su nombre usando HQL sobre la clase Ciudad
            Ciudad c = s.createQuery("FROM Ciudad c WHERE c.nombre = :nom", Ciudad.class)
                    .setParameter("nom", nombreCiudad)
                    .uniqueResult();

            // Si no se encuentra la ciudad, lanzamos un fallo voluntario para ir al catch
            if (c == null) {
                throw new IllegalArgumentException("No existe ninguna ciudad con ese nombre.");
            }

            // Asignamos la ciudad al pueblo y el pueblo a la lista de la ciuddaad
            c.addPueblo(p);

            // Al confirmar la transaccion, Hibernate ve la relacion y guarda el pueblo
            tx.commit();
            System.out.println("Pueblo guardado correctamente en la ciudad.");
        } catch (Exception ex) {
            // Si la ciudad no existe o hay nombre duplicado en la misma ciudad, deshacemos
            if (tx != null) tx.rollback();
            System.out.println("Error al guardar el pueblo: " + ex.getMessage());
        } finally {
            s.close();
        }
    }

    // Opcion c: Obtener la lista completa de ciudades ordenadas de la A a la Z
    public List<Ciudad> listarCiudades() {
        // try w res abre y cierra la sesion automaticamente
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            // HQL consulta sobre la clase Java Ciudad, no sobre la tabla de MySQL
            return s.createQuery("FROM Ciudad c ORDER BY c.nombre", Ciudad.class).list();
        }
    }

    // Opcion d: Obtener la lista de pueblos que pertenecen a una ciudad concreta
    public List<Pueblo> consultarPueblosDeCiudad(String nombreCiudad) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            // Con el punto (p.ciudad.nombre) navegamos desde el pueblo a su ciudad asociada
            return s.createQuery("FROM Pueblo p WHERE p.ciudad.nombre = :nom ORDER BY p.nombre", Pueblo.class)
                    .setParameter("nom", nombreCiudad)
                    .list();
        }
    }
}