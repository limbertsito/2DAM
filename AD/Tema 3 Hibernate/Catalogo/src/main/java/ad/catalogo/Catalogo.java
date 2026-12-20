/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ad.catalogo;

import ad.catalogo.controlador.ControladorCatalago;
import ad.catalogo.modelo.Categoria;
import ad.catalogo.util.HibernateUtil;
import java.util.List;

/**
 *
 * @author limbe
 */
public class Catalogo {

    public static void main(String[] args) {
        try {
            // 1. Iniciamos el controlador pasándole la SessionFactory
            ControladorCatalago controlador = new ControladorCatalago(HibernateUtil.getSessionFactory());

            System.out.println("--- Probando Inserción de Categoría ---");
            try {
                Integer idCat = controlador.insertarCategoria("Hogar", "Artículos para casa", "HOG01", true);
                System.out.println(" Categoría creada con ID: " + idCat);
            } catch (Exception e) {
                System.out.println("ℹ️ Info: " + e.getMessage());
            }

            System.out.println("\n--- Listado de Categorías ---");
            List<Categoria> lista = controlador.listarCategorias();
            for (Categoria c : lista) {
                System.out.println("  " + c);
            }

        } finally {
            // 2. Liberamos los recursos de Hibernate al terminar
            HibernateUtil.cerrar();
            System.out.println("\n🔒 Conexión de Hibernate cerrada correctamente.");
        }

    }
}
