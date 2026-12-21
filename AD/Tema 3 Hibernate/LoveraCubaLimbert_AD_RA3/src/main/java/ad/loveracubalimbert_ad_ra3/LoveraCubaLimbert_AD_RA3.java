/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ad.loveracubalimbert_ad_ra3;

import ad.loveracubalimbert_ad_ra3.controlador.ControladorGeografia;
import ad.loveracubalimbert_ad_ra3.dao.GeografiaDAO;
import ad.loveracubalimbert_ad_ra3.util.HibernateUtil;
import ad.loveracubalimbert_ad_ra3.vista.VistaGeografia;

/**
 *
 * @author limbe
 */
public class LoveraCubaLimbert_AD_RA3 {

    public static void main(String[] args) {
        //1 Primera prueba para ver que conecta bien
        
//        HibernateUtil.getSessionFactory();
//        System.out.println("Tablas creadas correctamente.");
//        HibernateUtil.cerrar();

        GeografiaDAO dao = new GeografiaDAO();
        VistaGeografia vista = new VistaGeografia();
        
        ControladorGeografia controlador= new  ControladorGeografia(dao, vista);
        controlador.iniciar();
    }
}
