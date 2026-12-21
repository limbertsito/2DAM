/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.lovera_cuba_limbert_ad_examen_ra3.modelo;

import jakarta.persistence.*;
import java.util.List;

/**
 *
 * @author limbert.lovcub
 */
@Entity
@Table(name = "refugio")
public class Refugio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, unique = true, length = 50)
    private String nombre;
    @Column(nullable = false, length = 30)
    private String localidad;
    @Column(nullable = false, length = 3)
    private String cod_refugio;
    @Column(nullable = false)
    private boolean activo;

    @OneToMany(mappedBy = "refugio", cascade = CascadeType.ALL)
    private List<Animal> animales;

    public Refugio() {
    }

    public Refugio(String nombre, String localidad, String cod_refugio, boolean activo) {
        this.nombre = nombre;
        this.localidad = localidad;
        this.cod_refugio = cod_refugio;
        this.activo = activo;
    }

    public void addAnimal(Animal a) {
        animales.add(a);
        a.setRefugio(this);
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

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getCod_refugio() {
        return cod_refugio;
    }

    public void setCod_refugio(String cod_refugio) {
        this.cod_refugio = cod_refugio;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<Animal> getAnimales() {
        return animales;
    }

    public void setAnimales(List<Animal> animales) {
        this.animales = animales;
    }

    @Override
    public String toString() {
        return "Refugio{" + "id=" + id + ", nombre=" + nombre + ", localidad=" + localidad + ", cod_refugio=" + cod_refugio + ", activo=" + activo + '}';
    }

}
