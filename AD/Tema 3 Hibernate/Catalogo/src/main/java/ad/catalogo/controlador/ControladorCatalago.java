/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.catalogo.controlador;

import ad.catalogo.dao.CategoriaDAO;
import ad.catalogo.dao.ProductoDAO;
import ad.catalogo.modelo.Categoria;
import ad.catalogo.modelo.Producto;
import java.util.List;
import java.util.Scanner;
import org.hibernate.SessionFactory;

/**
 *
 * @author limbe
 */
public class ControladorCatalago {

    private final CategoriaDAO categorias;
    private final ProductoDAO productos;

    public ControladorCatalago(SessionFactory fabrica) {
        this.categorias = new CategoriaDAO(fabrica);
        this.productos = new ProductoDAO(fabrica);
    }

    // Método auxiliar para validar cadenas de texto (obligatorias y longitud máxima)
    private String texto(String valor, String campo, int maximo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " es obligatorio.");
        }
        valor = valor.trim();
        if (valor.length() > maximo) {
            throw new IllegalArgumentException(campo + " es demasiado largo (máx. " + maximo + " caracteres).");
        }
        return valor;
    }

    // Valida y llama al DAO para insertar categoría
    public Integer insertarCategoria(String nombre, String descripcion, String codigo, boolean activa) {
        nombre = texto(nombre, "Nombre", 50);
        descripcion = texto(descripcion, "Descripción", 30);
        codigo = codigo == null ? "" : codigo.trim();
        if (codigo.length() != 5) {
            throw new IllegalArgumentException("El código debe tener exactamente 5 caracteres.");
        }
        return categorias.insertar(new Categoria(nombre, descripcion, codigo, activa));
    }
    // Operaciones delegadas a los DAO
    public List<Categoria> listarCategorias() {
        return categorias.listar();
    }
    public List<Producto> listarProductosPorCategoria(String nombreCat) {
        return productos.listarPorCategoria(nombreCat);
    }
    public List<Object[]> contarProductosPorCategoria() {
        return productos.contarProductosPorCategoria();
    }
}
