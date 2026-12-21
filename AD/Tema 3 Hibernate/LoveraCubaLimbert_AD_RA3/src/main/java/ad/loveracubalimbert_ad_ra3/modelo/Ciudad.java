/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.loveracubalimbert_ad_ra3.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import java.util.List;
import jakarta.persistence.*;

/**
 *
 * @author limbe
 */
@Entity
@Table(name = "ciudad")
public class Ciudad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(nullable = false, length = 30)
    private String provincia;
    
    //@Size(min=3, max=50)Tamaño entre límites; permite null. 
    //@Min(0) / @Max(10)Límites numéricos inclusivos; permiten null. 
    //@Email
    @Column(nullable = false, name = "cod_postal", length = 5)
    private String codigoPostal;
    
    
    // Ampliación: colocar sobre la entidad Producto. 
    //@Check(name = "ck_stock_no_negativo",
    //constraints = "stock is null or stock >= 0") 
    @Column(nullable = false)
    private int habitantes;

    @Column(nullable = false)
    private boolean capital;

    @OneToMany(mappedBy = "ciudad", cascade = CascadeType.ALL)
    private List<Pueblo> pueblos;

    public Ciudad() {
    }

    public Ciudad(String nombre, String provincia, String codigoPostal, int habitantes, boolean capital) {
        this.nombre = nombre;
        this.provincia = provincia;
        this.codigoPostal = codigoPostal;
        this.habitantes = habitantes;
        this.capital = capital;
    }

    public void addPueblo(Pueblo p) {
        pueblos.add(p);
        p.setCiudad(this);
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

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public int getHabitantes() {
        return habitantes;
    }

    public void setHabitantes(int habitantes) {
        this.habitantes = habitantes;
    }

    public boolean isCapital() {
        return capital;
    }

    public void setCapital(boolean capital) {
        this.capital = capital;
    }

    public List<Pueblo> getPueblos() {
        return pueblos;
    }

    public void setPueblos(List<Pueblo> pueblos) {
        this.pueblos = pueblos;
    }

    @Override
    public String toString() {
        return "Ciudad{" + "id=" + id + ", nombre=" + nombre + ", provincia=" + provincia + ", codigoPostal=" + codigoPostal + ", habitantes=" + habitantes + ", capital=" + capital + '}';
    }

}
