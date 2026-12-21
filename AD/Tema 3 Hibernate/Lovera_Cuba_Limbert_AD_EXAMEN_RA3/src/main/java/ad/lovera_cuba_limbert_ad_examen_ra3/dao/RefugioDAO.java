/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.lovera_cuba_limbert_ad_examen_ra3.dao;

import ad.lovera_cuba_limbert_ad_examen_ra3.modelo.Animal;
import ad.lovera_cuba_limbert_ad_examen_ra3.modelo.Refugio;
import ad.lovera_cuba_limbert_ad_examen_ra3.util.HibernateUtil;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author limbert.lovcub
 */
public class RefugioDAO {

    public boolean insertarRefugio(Refugio r) {
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.persist(r);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            System.out.println("Error al insertar refugio: " + e.getMessage());
            return false;
        }
    }

    public List<Refugio> consultarRefugios() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("FROM Refugio r ORDER BY r.nombre", Refugio.class).list(); // Devuelve una lista
        }
    }
    
    public boolean insertarAnimal(String nombreRefugio,Animal a){
        Transaction tx = null;
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();

          
            Refugio r = s.createQuery("FROM Refugio r WHERE r.nombre = :nombre", Refugio.class)
                    .setParameter("nombre", nombreRefugio)
                    .uniqueResult();

            //Colmprobamos que el objeto existe
            if (r == null) {
                System.out.println("Error: No existe el refugio '" + nombreRefugio + "'");
                tx.rollback();
                return false;
            }

           
            r.addAnimal(a);

            
            s.persist(a);
            tx.commit();
            return true;

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback(); // Salta si viola la restricción única denombre
            }
            System.out.println("Error al insertar animal: " + e.getMessage());
            return false;
        }
    
    }

}
