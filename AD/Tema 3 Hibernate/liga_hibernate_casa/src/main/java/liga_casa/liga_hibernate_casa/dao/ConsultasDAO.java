/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package liga_casa.liga_hibernate_casa.dao;

import java.util.List;
import liga_casa.liga_hibernate_casa.modelo.Equipo;
import liga_casa.liga_hibernate_casa.modelo.Jugador;
import liga_casa.liga_hibernate_casa.util.HibernateUtil;
import org.hibernate.Session;

/**
 *
 * @author limbe
 */
public class ConsultasDAO {

    // 1. Todos los equipos, ordenados por nombre
    public List<Equipo> listarEquipos() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Equipo e ORDER BY e.nombre", Equipo.class).list();
        }
    }

    // 2. Cuántos equipos hay (una sola fila: uniqueResult)
    public Long contarEquipos() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("SELECT COUNT(e) FROM Equipo e", Long.class).uniqueResult();
        }
    }

    // 3. Jugadores de un equipo (parámetro con nombre)
    public List<Jugador> jugadoresDeEquipo(String nombreEquipo) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Jugador j WHERE j.equipo.nombre = :nombre ORDER BY j.dorsal",
                    Jugador.class)
                    .setParameter("nombre", nombreEquipo)
                    .list();
        }
    }

    // 4. Jugadores de una posición
    public List<Jugador> jugadoresPorPosicion(String posicion) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Jugador j WHERE j.posicion = :pos ORDER BY j.nombre",
                    Jugador.class)
                    .setParameter("pos", posicion)
                    .list();
        }
    }

    // 5. Los n máximos goleadores
    public List<Jugador> maximosGoleadores(int n) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Jugador j ORDER BY j.goles DESC", Jugador.class)
                    .setMaxResults(n)
                    .list();
        }
    }

    // 6. Goles totales de un equipo (función de agregado)
    public Long golesDeEquipo(String nombreEquipo) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("SELECT SUM(j.goles) FROM Jugador j WHERE j.equipo.nombre = :nombre",
                    Long.class)
                    .setParameter("nombre", nombreEquipo)
                    .uniqueResult();
        }
    }

    // 7. Número de jugadores de cada equipo (GROUP BY: cada fila es un Object[])
    public List<Object[]> jugadoresPorEquipo() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("SELECT e.nombre, COUNT(j) FROM Equipo e JOIN e.jugadores j "
                    + "GROUP BY e.nombre ORDER BY e.nombre", Object[].class)
                    .list();
        }
    }

    // 8. Jugadores de los equipos de una ciudad (JOIN explícito)
    public List<Jugador> jugadoresDeCiudad(String ciudad) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("SELECT j FROM Jugador j JOIN j.equipo e "
                    + "WHERE e.ciudad = :ciudad ORDER BY j.nombre", Jugador.class)
                    .setParameter("ciudad", ciudad)
                    .list();
        }
    }
}
