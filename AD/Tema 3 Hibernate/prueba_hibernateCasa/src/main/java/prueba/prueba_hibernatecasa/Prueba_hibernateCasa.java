/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package prueba.prueba_hibernatecasa;

import org.hibernate.Session;
import prueba.prueba_hibernatecasa.dao.AlumnoDAO;
import prueba.prueba_hibernatecasa.modelo.Alumno;
import prueba.prueba_hibernatecasa.util.HibernateUtil;

/**
 *
 * @author limbe
 */
public class Prueba_hibernateCasa {

    public static void main(String[] args) {

//        //Abruimos y cerramos la session s
//        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
//            Alumno a = s.get(Alumno.class, 1);
//            System.out.println("Alumno leído: " + a);
//        }
//        //aqqui cerramos la sesison factory 
//        HibernateUtil.cerrar();
        AlumnoDAO dao = new AlumnoDAO();
        Alumno nuevo = new Alumno("Lucía", "Sánchez Ramos", "lucia.sanram2@educa.jcyl.es", 20);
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
