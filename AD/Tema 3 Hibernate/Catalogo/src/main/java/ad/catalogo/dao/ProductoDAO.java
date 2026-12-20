/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.catalogo.dao;

import java.util.List;
import ad.catalogo.modelo.Producto;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

/**
 *
 * @author limbe
 */
public class ProductoDAO {

    private final SessionFactory fabrica;

    public ProductoDAO(SessionFactory fabrica) {
        this.fabrica = fabrica;
    }

    // 1. Guardar producto (con transacción)
    public Integer insertar(Producto p) {
        try (Session s = fabrica.openSession()) {
            Transaction tx = s.beginTransaction();
            try {
                s.persist(p);
                tx.commit();
                return p.getId();
            } catch (RuntimeException ex) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw ex;
            }
        }
    }

    // 2. Listar productos por nombre de categoría (HQL usando navegación .)
    public List<Producto> listarPorCategoria(String nombreCategoria) {
        try (Session s = fabrica.openSession()) {
            String hql = "FROM Producto p WHERE p.categoria.nombre = :catNombre ORDER BY p.nombre";
            return s.createQuery(hql, Producto.class)
                    .setParameter("catNombre", nombreCategoria)
                    .list();
        }
    }

    // 3. Listar productos con precio mayor a un mínimo
    public List<Producto> listarPorPrecioMinimo(Double precioMin) {
        try (Session s = fabrica.openSession()) {
            String hql = "FROM Producto p WHERE p.precio > :min ORDER BY p.precio DESC";
            return s.createQuery(hql, Producto.class)
                    .setParameter("min", precioMin)
                    .list();
        }
    }

    // 4. Contar cuántos productos tiene cada categoría (GROUP BY con Object[])
    @SuppressWarnings("unchecked")
    public List<Object[]> contarProductosPorCategoria() {
        try (Session s = fabrica.openSession()) {
            String hql = "SELECT c.nombre, COUNT(p) FROM Categoria c JOIN c.productos p GROUP BY c.nombre";
            return s.createQuery(hql, Object[].class).list();
        }
    }
}
