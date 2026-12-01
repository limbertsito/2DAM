/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba.prueba_hibernate.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import prueba.prueba_hibernate.modelo.Alumno;
import prueba.prueba_hibernate.util.HibernateUtil;

/**
 *
 * @author limbert.lovcub
 */
public class AlumnoDAO {
    // INSERT

    public void insertar(Alumno a) {
        Session s = HibernateUtil.getSessionFactory().openSession(); // abrir sesión
        Transaction tx = s.beginTransaction(); // empezar transacción
        s.persist(a); // guardar el objeto
        tx.commit(); // confirmar
        s.close(); // cerrar sesión

    }
    // SELECT por id (devuelve null si no existe)

    public Alumno buscar(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
                                //Solo busca a traves de la clave primaria
        Alumno a = s.get(Alumno.class, id); // leer no necesita transacción
        s.close();
        return a;
    }

// UPDATE
    public void actualizar(Alumno a) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.merge(a); // copia los datos del objeto a la fila  , le pasamos un alumno comitea 
        tx.commit();
        s.close();
    }
    // DELETE: primero se carga y después se borra

    public void borrar(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        Alumno a = s.get(Alumno.class, id);
        s.remove(a); //borramos
        tx.commit(); // commiteamos
        s.close();
    }
}
