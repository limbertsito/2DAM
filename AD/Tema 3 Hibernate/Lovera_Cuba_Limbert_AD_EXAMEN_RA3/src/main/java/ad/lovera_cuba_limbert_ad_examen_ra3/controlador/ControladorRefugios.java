/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.lovera_cuba_limbert_ad_examen_ra3.controlador;

import ad.lovera_cuba_limbert_ad_examen_ra3.dao.RefugioDAO;
import ad.lovera_cuba_limbert_ad_examen_ra3.modelo.Animal;
import ad.lovera_cuba_limbert_ad_examen_ra3.modelo.Refugio;
import ad.lovera_cuba_limbert_ad_examen_ra3.util.HibernateUtil;
import ad.lovera_cuba_limbert_ad_examen_ra3.vista.VistaRefugio;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author limbert.lovcub
 */
public class ControladorRefugios {

    private VistaRefugio vista;
    private RefugioDAO dao;

    public ControladorRefugios(VistaRefugio vista, RefugioDAO dao) {
        this.vista = vista;
        this.dao = dao;
    }

    public void insertarRefugioNorte() {

        dao.insertarRefugio(new Refugio("Norte", "Salamanca", "N01", true));
    }

    public void mostrarRefugios(List<Refugio> refugios) {
        if (refugios.isEmpty()) {
            System.out.println("No hay refugios registradas.");
            return;
        }
        System.out.println("\n--- LISTADO DE REFUGIOS ---");
        //lo mostramos
        refugios.forEach(r -> System.out.println(" • " + r));
    }

    public List<Refugio> consultarRefugios() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Refugio r ORDER BY r.nombre", Refugio.class).list(); // Devuelve una lista
        }
    }

    public void insertarRefugioSur() {

        dao.insertarRefugio(new Refugio("Sur", "Zamora", "S01", true));
    }

    public void insertarAnimal(String nombreRefugio, Animal a) {
        dao.insertarAnimal(nombreRefugio, a);
    }

    public LocalDate comprobarFechaOpcional(String msg) {

        String entrada = msg.trim();
        if (entrada.isEmpty()) {
            return null; // Devuelve NULL si pulsa Intro
        }

        try {
            return LocalDate.parse(entrada);

        } catch (DateTimeParseException e) {
            System.out.println("Formato de fecha incorrecto (debe ser AAAA-MM-DD). Se asignará null.");
            return null;
        }
    }

    public void mostrarAnimal(List<Animal> pueblos, String refugio) {
        if (pueblos.isEmpty()) {
            System.out.println("No hay animal registrados para el refugio: " + refugio);
            return;
        }
        System.out.println("\n--- ANIMAL DE " + refugio.toUpperCase() + " ---");
        pueblos.forEach(p -> System.out.println(" • " + p));
    }

    public List<Animal> consultarAnimalesDeRefugio(String nombreRefugio) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                    //se usa ciudad porque es como se llama el atributo en java en sql es ciudad_id
                    "FROM Animal a WHERE a.refugio.nombre = :nombre ORDER BY a.nombre",
                    Animal.class)
                    .setParameter("nombre", nombreRefugio)
                    .list();
        }
    }
}
