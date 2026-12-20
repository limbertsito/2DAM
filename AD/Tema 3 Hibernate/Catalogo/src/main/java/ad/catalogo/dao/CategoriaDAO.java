/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.catalogo.dao;

import ad.catalogo.modelo.Categoria;
import jakarta.persistence.*;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

/**
 *
 * @author limbe
 */
public class CategoriaDAO {

    private final SessionFactory fabrica;

    public CategoriaDAO(SessionFactory fabrica) {
        this.fabrica = fabrica;
    }

    public Integer insertar(Categoria c) {
        try (Session s = fabrica.openSession()) { // Abre la sesión de trabajo
            Transaction tx = s.beginTransaction(); // 1. Inicia la transacción
            try {
                s.persist(c);   // 2. Prepara la inserción del objeto Categoria
                tx.commit();    // 3. Confirma el guardado en MySQL
                return c.getId(); // Devuelve el id asignado por la BD
            } catch (RuntimeException ex) {
                if (tx.isActive()) {
                    tx.rollback(); // Deshace si salta un error (ej: nombre duplicado)
                }
                throw ex; // Reorganiza la excepción para avisar al controlador
            }
        }
    }

    // 2. Listar todas las categorías ordenadas por nombre (Lectura HQL)
    public List<Categoria> listar() {
        try (Session s = fabrica.openSession()) {
            return s.createQuery("FROM Categoria c ORDER BY c.nombre", Categoria.class).list();
        }
    }

    // 3. Buscar categoría por nombre exacto (Lectura HQL)
    public Categoria buscarPorNombre(String nombre) {
        try (Session s = fabrica.openSession()) {
            return s.createQuery("FROM Categoria c WHERE c.nombre = :n", Categoria.class)
                    .setParameter("n", nombre)
                    .uniqueResult(); // Devuelve null si no existe
        }
    }

    public void borrar(Integer id) {
        try (Session s = fabrica.openSession()) {
            Transaction tx = s.beginTransaction();
            try {
                Categoria c = s.get(Categoria.class, id);
                if (c != null) {
                    s.remove(c); // La entidad está gestionada
                }
                tx.commit();
            } catch (RuntimeException ex) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw ex;
            }
        }
    }
}
