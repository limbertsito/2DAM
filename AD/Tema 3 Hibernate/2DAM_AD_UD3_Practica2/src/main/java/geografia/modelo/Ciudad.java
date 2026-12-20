/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package geografia.modelo;

import java.util.List;
import jakarta.persistence.*;
import java.util.ArrayList;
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

    // name = "cod_postal" cambia el nombre de la columna en la tabla de MySQL
    @Column(name = "cod_postal", nullable = false, length = 5)
    private String codigoPostal;

    @Column(nullable = false)
    private int habitantes;

    @Column(nullable = false)
    private boolean capital;
    
    // Relacion 1:N (Una ciudad ==> Muchos pueblos)
    // mappedBy apunta al atributo "ciudad" de la clase Pueblo
    // cascade = CascadeType.ALL hace que al guardar/borrar la ciudad, afecte a sus pueblos
    @OneToMany(mappedBy = "ciudad", cascade = CascadeType.ALL)
    private List<Pueblo> pueblos = new ArrayList<>();

    // Constructor vacío obligatorio para Hibefrnate
    public Ciudad() {
    }

    // Constructor con campos (sin id ni lista de puebloss)
    public Ciudad(String nombre, String provincia, String codigoPostal, int habitantes, boolean capital) {
        this.nombre = nombre;
        this.provincia = provincia;
        this.codigoPostal = codigoPostal;
        this.habitantes = habitantes;
        this.capital = capital;
    }

    // Meetodo auxiliar para vincular la ciudad a un pueblo en ambos lados de la memoria
    public void addPueblo(Pueblo p) {
        pueblos.add(p);
        p.setCiudad(this);
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public String getCodigoPostal() { return codigoPostal; }
    public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }

    public int getHabitantes() { return habitantes; }
    public void setHabitantes(int habitantes) { this.habitantes = habitantes; }

    public boolean isCapital() { return capital; }
    public void setCapital(boolean capital) { this.capital = capital; }

    public List<Pueblo> getPueblos() { return pueblos; }
    public void setPueblos(List<Pueblo> pueblos) { this.pueblos = pueblos; }


    @Override
    public String toString() {
        return "Ciudad{id=" + id + ", nombre='" + nombre + "', provincia='" + provincia + "', cp='" + codigoPostal + "', habitantes=" + habitantes + ", capital=" + capital + '}';
    }
}
