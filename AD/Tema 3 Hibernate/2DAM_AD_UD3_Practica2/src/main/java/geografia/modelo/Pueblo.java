/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geografia.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(
    name = "pueblo",
    uniqueConstraints = @UniqueConstraint(columnNames = {"nombre", "ciudad_id"})
)
public class Pueblo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 60)
    private String nombre;

    // Integer (objeto) en vezs de int para permitir NULL si no se especifica
    private Integer habitantes;

    private Integer altitud;

    @Column(name = "fecha_fundacion")
    private LocalDate fechaFundacion;

    // Lado dueño de la relacion: crea la clave ajena ciudad_id en la tabla pueblo
    @ManyToOne
    @JoinColumn(name = "ciudad_id", nullable = false)
    private Ciudad ciudad;

    // Constructor vacío obligatorio para Hibernate
    public Pueblo() {
    }

    // Constructor con datos (sin id ni la ciudad, que se asigna dinámicamente)
    public Pueblo(String nombre, Integer habitantes, Integer altitud, LocalDate fechaFundacion) {
        this.nombre = nombre;
        this.habitantes = habitantes;
        this.altitud = altitud;
        this.fechaFundacion = fechaFundacion;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getHabitantes() { return habitantes; }
    public void setHabitantes(Integer habitantes) { this.habitantes = habitantes; }

    public Integer getAltitud() { return altitud; }
    public void setAltitud(Integer altitud) { this.altitud = altitud; }

    public LocalDate getFechaFundacion() { return fechaFundacion; }
    public void setFechaFundacion(LocalDate fechaFundacion) { this.fechaFundacion = fechaFundacion; }

    public Ciudad getCiudad() { return ciudad; }
    public void setCiudad(Ciudad ciudad) { this.ciudad = ciudad; }

    // NOTA: En toString() solo mostramos el nombre de la ciudad para evitar bucles infinitos
    @Override
    public String toString() {
        return "Pueblo{id=" + id + ", nombre='" + nombre + "', habitantes=" + habitantes + ", altitud=" + altitud + ", fechaFundacion=" + fechaFundacion + ", ciudad=" + (ciudad != null ? ciudad.getNombre() : null) + '}';
    }
}