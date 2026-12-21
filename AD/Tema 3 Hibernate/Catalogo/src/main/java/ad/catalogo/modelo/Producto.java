/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.catalogo.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 *
 * @author limbe
 */
@Entity
@Table(name = "producto", uniqueConstraints = @UniqueConstraint(
        name = "uk_producto_nombre_categoria",
        columnNames = {"nombre", "categoria_id"}))
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 60)
    private String nombre;

    // Ampliación: colocar sobre la entidad Producto. 
    //@Check(name = "ck_stock_no_negativo",
    //constraints = "stock is null or stock >= 0") 
    private Integer stock;     // Integer admite nul
    private Integer pesoGramos; // Nombre de columna por defect

    @Column(name = "fecha_alta")
    private LocalDate fechaAlta;
  
    
    @ManyToOne(optional = false)

    // En Producto.java: muchos productos, una categoría
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    public Producto() {
    }

    public Producto(String nombre, Integer stock, Integer pesoGramos, LocalDate fechaAlta, Categoria categoria) {
        this.nombre = nombre;
        this.stock = stock;
        this.pesoGramos = pesoGramos;
        this.fechaAlta = fechaAlta;
        this.categoria = categoria;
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

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getPesoGramos() {
        return pesoGramos;
    }

    public void setPesoGramos(Integer pesoGramos) {
        this.pesoGramos = pesoGramos;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    
    // 4. toString (imprimiendo solo el nombre de la categoría)
    @Override
    public String toString() {
        return "Producto{"
                + "id=" + id
                + ", nombre='" + nombre + '\''
                + ", stock=" + stock
                + ", pesoGramos=" + pesoGramos
                + ", fechaAlta=" + fechaAlta
                + ", categoria=" + (categoria != null ? categoria.getNombre() : null)
                + '}';
    }

}
