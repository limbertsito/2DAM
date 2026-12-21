/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ad.lovera_cuba_limbert_ad_examen_ra3;

import ad.lovera_cuba_limbert_ad_examen_ra3.controlador.ControladorRefugios;
import ad.lovera_cuba_limbert_ad_examen_ra3.dao.RefugioDAO;
import ad.lovera_cuba_limbert_ad_examen_ra3.modelo.Animal;
import ad.lovera_cuba_limbert_ad_examen_ra3.modelo.Refugio;
import ad.lovera_cuba_limbert_ad_examen_ra3.util.HibernateUtil;
import ad.lovera_cuba_limbert_ad_examen_ra3.vista.VistaRefugio;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author limbert.lovcub
 */
public class Lovera_Cuba_Limbert_AD_EXAMEN_RA3 {

    public static void main(String[] args) {
//        HibernateUtil.getSessionFactory();
//        System.out.println("Tablas creadas correctamente.");
//        HibernateUtil.cerrar();
        VistaRefugio vista = new VistaRefugio();
        RefugioDAO dao = new RefugioDAO();
        ControladorRefugios controlador = new ControladorRefugios(vista, dao);
//        controlador.insertarRefugioNorte();

        //controlador.insertarRefugioSur();
        
        
//         List<Refugio>refugios = controlador.consultarRefugios();
//         controlador.mostrarRefugios(refugios);
        LocalDate fecha = controlador.comprobarFechaOpcional("2026-01-15");
//        controlador.insertarAnimal("Norte", new Animal("Luna",(Integer)12,(Integer)4500,fecha));
        
        List<Animal>animales = controlador.consultarAnimalesDeRefugio("Norte");
       // controlador.mostrarAnimal(animales, "Norte");
         
    }   
}
