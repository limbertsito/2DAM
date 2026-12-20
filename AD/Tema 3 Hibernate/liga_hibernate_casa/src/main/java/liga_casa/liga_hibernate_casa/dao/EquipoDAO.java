/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package liga_casa.liga_hibernate_casa.dao;

import liga_casa.liga_hibernate_casa.modelo.Equipo;
import liga_casa.liga_hibernate_casa.modelo.Jugador;
import liga_casa.liga_hibernate_casa.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author limbe
 */
public class EquipoDAO {

    // INSERT del equipo y, en cascada, de todos sus jugadores
    public void insertar(Equipo e) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            s.persist(e); // cascade: guarda también los jugadores
            tx.commit();
            System.out.println("Guardado: " + e);
        } catch (Exception ex) {
            if (tx != null) {
                tx.rollback(); // deshace TODO lo de la transacción
            }
            System.out.println("ROLLBACK al guardar " + e.getNombre() + ": " + ex.getMessage());
        } finally {
            s.close();

        }
    }

    // 2. UPDATE: cambiar a un jugador de equipo
    public void traspasar(int idJugador, int idEquipoNuevo) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            Jugador j = s.get(Jugador.class, idJugador);
            Equipo nuevo = s.get(Equipo.class, idEquipoNuevo);
            if (j == null || nuevo == null) {
                throw new IllegalArgumentException("no existe el jugador o el equipo");
            }
            j.setEquipo(nuevo); // sin merge: j está dentro de la sesión
            tx.commit(); // Hibernate ve el cambio y hace el UPDATE
            System.out.println("Traspaso hecho: " + j);
        } catch (Exception ex) {
            if (tx != null) {
                tx.rollback();
            }
            System.out.println("ROLLBACK del traspaso: " + ex.getMessage());
        } finally {
            s.close();
        }
    }

    // 3. DELETE del equipo y, en cascada, de todos sus jugadores
    public void borrar(int idEquipo) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            Equipo e = s.get(Equipo.class, idEquipo);
            if (e == null) {
                throw new IllegalArgumentException("no existe el equipo " + idEquipo);
            }
            s.remove(e); // cascade: borra antes sus jugadores
            tx.commit();
            System.out.println("Borrado: " + e);
        } catch (Exception ex) {
            if (tx != null) {
                tx.rollback();
            }
            System.out.println("ROLLBACK del borrado: " + ex.getMessage());
        } finally {
            s.close();
        }
    }
}
