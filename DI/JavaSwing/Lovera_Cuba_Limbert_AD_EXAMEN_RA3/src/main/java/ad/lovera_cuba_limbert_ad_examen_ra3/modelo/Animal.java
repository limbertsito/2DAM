/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.lovera_cuba_limbert_ad_examen_ra3.modelo;

import java.time.LocalDate;
import jakarta.persistence.*;

/**
 *
 * @author limbert.lovcub
 */
@Entity
@Table(name = "animal", uniqueConstraints = @UniqueConstraint(columnNames = {"nombre"}))
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, length = 60)
    private String nombre;

    private Integer edad_meses;

    private Integer peso_gramos;

    private LocalDate fecha_ingreso;

    @ManyToOne
    @JoinColumn(name = "refugio_id", nullable = false)
    private Refugio refugio;

    public Animal() {
    }

    public Animal(String nombre, Integer edad_meses, Integer peso_gramos, LocalDate fecha_ingreso) {
        this.nombre = nombre;
        this.edad_meses = edad_meses;
        this.peso_gramos = peso_gramos;
        this.fecha_ingreso = fecha_ingreso;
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

    public Integer getEdad_meses() {
        return edad_meses;
    }

    public void setEdad_meses(Integer edad_meses) {
        this.edad_meses = edad_meses;
    }

    public Integer getPeso_gramos() {
        return peso_gramos;
    }

    public void setPeso_gramos(Integer peso_gramos) {
        this.peso_gramos = peso_gramos;
    }

    public LocalDate getFecha_ingreso() {
        return fecha_ingreso;
    }

    public void setFecha_ingreso(LocalDate fecha_ingreso) {
        this.fecha_ingreso = fecha_ingreso;
    }

    public Refugio getRefugio() {
        return refugio;
    }

    public void setRefugio(Refugio refugio) {
        this.refugio = refugio;
    }

    @Override
    public String toString() {
        return "Animal{" + "id=" + id + ", nombre=" + nombre + ", edad_meses=" + edad_meses + ", peso_gramos=" + peso_gramos + ", fecha_ingreso=" + fecha_ingreso + ", refugio=" + (refugio != null ? refugio.getNombre() : null) + '}';
    }

}
