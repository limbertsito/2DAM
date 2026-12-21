/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.loveracubalimbert_ad_ra3.modelo;

import java.time.LocalDate;
import jakarta.persistence.*;

/**
 *
 * @author limbe
 */
@Entity
@Table(name = "pueblo",
        //ponemos esto porqeu nos pone que no puede repetirse la pareja nombre, y ciudad 
        //en nuestro caso nuestra columan ciudad se llama ciudad_id
        uniqueConstraints = @UniqueConstraint(columnNames = {"nombre", "ciudad_id"}))
public class Pueblo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Integer id;
    
    @Column(nullable = false,unique = false,length = 60)
    private String nombre;
    
    
    private Integer habitantes; // Integer (no int) para admitir null

    private Integer altitud;// Integer para admitir null
    
    //@Check(name = "ck_orden_fechas", constraints = "fecha_fin >= fecha_inicio") 
    @Column(name = "fecha_fundacion")
    private LocalDate fechaFundacion;// LocalDate opcional (null)

    @ManyToOne
    @JoinColumn(name = "ciudad_id", nullable = false)
    private Ciudad ciudad;

    public Pueblo() {
    }

    public Pueblo(String nombre, Integer habitantes, Integer altitud, LocalDate fechaFundacion) {
        this.nombre = nombre;
        this.habitantes = habitantes;
        this.altitud = altitud;
        this.fechaFundacion = fechaFundacion;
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

    public Integer getHabitantes() {
        return habitantes;
    }

    public void setHabitantes(Integer habitantes) {
        this.habitantes = habitantes;
    }

    public Integer getAltitud() {
        return altitud;
    }

    public void setAltitud(Integer altitud) {
        this.altitud = altitud;
    }

    public LocalDate getFechaFundacion() {
        return fechaFundacion;
    }

    public void setFechaFundacion(LocalDate fechaFundacion) {
        this.fechaFundacion = fechaFundacion;
    }

    public Ciudad getCiudad() {
        return ciudad;
    }

    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }

    @Override
    public String toString() {
        return "Pueblo{" + "id=" + id + ", nombre=" + nombre + ", habitantes=" + habitantes + ", altitud=" + altitud + ", fechaFundacion=" + fechaFundacion +
                ",ciudad=" + (ciudad != null ? ciudad.getNombre() : null) +'}';
    }
    
    
}
