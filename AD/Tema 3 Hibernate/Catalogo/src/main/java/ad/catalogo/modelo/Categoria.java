/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.catalogo.modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author limbe
 */
@Entity
@Table(name = "categoria")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(nullable = false, length = 30)
    private String descripcion;

    @Column(name = "cod_categoria", nullable = false, length = 5)
    private String codigo;

    @Column(nullable = false)
    private boolean activa;
    
    @OneToMany(mappedBy = "categoria",fetch = FetchType.LAZY)
    private List<Producto> productos = new ArrayList<>();
    
    public void addProducto(Producto p) {
    productos.add(p);   // 1. Añade el producto a la lista de la categoría
    p.setCategoria(this); // 2. Le asigna esta categoría al producto
}
    public Categoria() {
    }

    public Categoria(String nombre, String descripcion, String codigo, boolean activa) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.codigo = codigo;
        this.activa = activa;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    @Override
    public String toString() {
        return "Categoria{" + "id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", codigo=" + codigo + ", activa=" + activa + '}';
    }

}
