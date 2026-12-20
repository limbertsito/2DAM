/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package liga_casa.liga_hibernate_casa;

import java.util.List;
import liga_casa.liga_hibernate_casa.dao.ConsultasDAO;
import liga_casa.liga_hibernate_casa.dao.EquipoDAO;
import liga_casa.liga_hibernate_casa.modelo.Equipo;
import liga_casa.liga_hibernate_casa.modelo.Jugador;
import liga_casa.liga_hibernate_casa.util.HibernateUtil;

/**
 *
 * @author limbe
 */
public class Liga_hibernate_casa {

    public static void main(String[] args) {

//        EquipoDAO dao = new EquipoDAO();
//
//        Equipo pucela = new Equipo("Real Valladolid", "Valladolid");
//        pucela.addJugador(new Jugador("Álvaro Martín", "Portero", 1, 0));
//        pucela.addJugador(new Jugador("Hugo Sanz", "Defensa", 4, 1));
//        pucela.addJugador(new Jugador("Iván Rojo", "Centrocampista", 8, 3));
//        pucela.addJugador(new Jugador("Pablo Ortega", "Delantero", 9, 11));
//        pucela.addJugador(new Jugador("Kike Navas", "Centrocampista", 16, 1));
//        dao.insertar(pucela);
//
//        Equipo burgos = new Equipo("Burgos CF", "Burgos");
//        burgos.addJugador(new Jugador("Diego Alonso", "Portero", 1, 0));
//        burgos.addJugador(new Jugador("Sergio Calvo", "Defensa", 5, 2));
//        burgos.addJugador(new Jugador("Adrián Gil", "Delantero", 7, 9));
//        burgos.addJugador(new Jugador("Raúl Pastor", "Centrocampista", 10, 6));
//        dao.insertar(burgos);
//
//        Equipo cultural = new Equipo("Cultural Leonesa", "León");
//        cultural.addJugador(new Jugador("Marcos Vega", "Portero", 13, 0));
//        cultural.addJugador(new Jugador("Daniel Moro", "Centrocampista", 6, 4));
//        cultural.addJugador(new Jugador("Óscar Lobo", "Delantero", 11, 13));
//        dao.insertar(cultural);
//
//        HibernateUtil.cerrar();
//        ConsultasDAO c = new ConsultasDAO();
//
//        System.out.println("--- Equipos (" + c.contarEquipos() + ") ---");
//        for (Equipo e : c.listarEquipos()) {
//            System.out.println("  " + e);
//        }
//
//        System.out.println("--- Jugadores del Burgos CF ---");
//        mostrar(c.jugadoresDeEquipo("Burgos CF"));
//
//        System.out.println("--- Delanteros ---");
//        mostrar(c.jugadoresPorPosicion("Delantero"));
//
//        System.out.println("--- Los 3 máximos goleadores ---");
//        mostrar(c.maximosGoleadores(3));
//
//        System.out.println("--- Goles de la Cultural: " + c.golesDeEquipo("Cultural Leonesa"));
//
//        System.out.println("--- Jugadores por equipo ---");
//        for (Object[] fila : c.jugadoresPorEquipo()) {
//            System.out.println("  " + fila[0] + ": " + fila[1]);
//        }
//
//        System.out.println("--- Jugadores de equipos de León ---");
//        mostrar(c.jugadoresDeCiudad("León"));
//
//        HibernateUtil.cerrar();
//    }
//
//    // Una línea por jugador: dorsal, nombre, equipo y goles
//    private static void mostrar(List<Jugador> lista) {
//        for (Jugador j : lista) {
//            System.out.println("  " + j.getDorsal() + " "
//                    + j.getNombre() + " ("
//                    + j.getEquipo().getNombre() + ") " + j.getGoles() + " goles");
//        }
//    }
        EquipoDAO dao = new EquipoDAO();
        ConsultasDAO c = new ConsultasDAO();

        // 1. Traspaso correcto: Pablo Ortega (id 4) al Burgos CF (id 2)
        dao.traspasar(4, 2);

        // 2. Traspaso imposible: el jugador 99 no existe
        dao.traspasar(99, 2);

        // 3. Un jugador sin nombre: falla y se deshace TODO (equipo incluido)
        Equipo numancia = new Equipo("CD Numancia", "Soria");
        numancia.addJugador(new Jugador("Luis Yagüe", "Portero", 1, 0));
        numancia.addJugador(new Jugador(null, "Defensa", 2, 0)); // ¡Nombre nulo!
        dao.insertar(numancia);

        System.out.println("Equipos tras el rollback: " + c.contarEquipos());

        // 4. Ahora bien: se guarda y después se borra con sus jugadores
        Equipo zamora = new Equipo("Zamora CF", "Zamora");
        zamora.addJugador(new Jugador("Rubén Toro", "Portero", 1, 0));
        dao.insertar(zamora);

        System.out.println("Equipos tras insertar: " + c.contarEquipos());

        dao.borrar(zamora.getId());

        System.out.println("Equipos tras borrar: " + c.contarEquipos());

        HibernateUtil.cerrar();
    }
}
