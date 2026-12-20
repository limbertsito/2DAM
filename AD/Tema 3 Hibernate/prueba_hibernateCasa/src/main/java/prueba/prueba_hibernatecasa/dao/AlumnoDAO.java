/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba.prueba_hibernatecasa.dao;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;
import prueba.prueba_hibernatecasa.modelo.Alumno;
import prueba.prueba_hibernatecasa.util.HibernateUtil;

/**
 *
 * @author limbe
 */
public class AlumnoDAO {

    // INSERT
    public void insertar(Alumno a) {
        Session s = HibernateUtil.getSessionFactory().openSession(); // abrir sesión
        Transaction tx = s.beginTransaction();                       // empezar transacción
        s.persist(a);                                                // guardar el objeto
        tx.commit();                                                 // confirmar
        s.close();                                                   // cerrar sesión
    }

    // DELETE: primero se carga y después se borra
    public void borrar(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession(); // abrir sesión
        Transaction tx = s.beginTransaction();                       // empezar transacción
        Alumno a = s.get(Alumno.class, id);
        s.remove(a);
        tx.commit();
        s.close();
    }

    public void actualizar(Alumno a) {
        Session s = HibernateUtil.getSessionFactory().openSession(); // abrir sesión
        Transaction tx = s.beginTransaction();                       // empezar transacción
        s.merge(a);// copia los datos del objeto a la fila
        tx.commit();
        s.close();
    }

    public Alumno buscar(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession(); // abrir sesión
        Alumno a = s.get(Alumno.class, id);// leer no necesita transacción
        s.close();
        return a;
    }
}
