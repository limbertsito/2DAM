/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package prueba.prueba_hibernate;

import org.hibernate.Session;
import prueba.prueba_hibernate.dao.AlumnoDAO;
import prueba.prueba_hibernate.modelo.Alumno;
import prueba.prueba_hibernate.util.HibernateUtil;

/**
 *
 * @author limbert.lovcub
 */
public class Prueba_hibernate {

    public static void main(String[] args) {

        AlumnoDAO dao = new AlumnoDAO();
        Alumno nuevo = new Alumno("Lucía", "Sánchez Ramos", "lucia.sanram@educa.jcyl.es", 20);
        dao.insertar(nuevo);
        System.out.println("Insertado: " + dao.buscar(nuevo.getId()));
        nuevo.setEdad(21);
        dao.actualizar(nuevo);
        System.out.println("Actualizado: " + dao.buscar(nuevo.getId()));
        dao.borrar(nuevo.getId());
        System.out.println("Después de borrar: " + dao.buscar(nuevo.getId()));
        HibernateUtil.cerrar();
    }
}
