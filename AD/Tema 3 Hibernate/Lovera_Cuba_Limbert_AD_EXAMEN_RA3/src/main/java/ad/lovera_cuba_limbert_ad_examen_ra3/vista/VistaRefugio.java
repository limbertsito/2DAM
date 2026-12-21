/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.lovera_cuba_limbert_ad_examen_ra3.vista;

import ad.lovera_cuba_limbert_ad_examen_ra3.modelo.Refugio;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author limbert.lovcub
 */
public class VistaRefugio {

    private final Scanner sc = new Scanner(System.in);

    public Refugio pedirDatosRefugio() {
        System.out.println("===DATOS NUEVA CIUDAD===");
        String nombre = pedirCadena("Nombre del refugio", 1, 50);
        String localidad = pedirCadena("Nombre de la localidad", 1, 30);
        String cod_refugio = pedirCadena("Codiog de refugio(3 caracteres)", 3, 3);
        boolean activo = pedirBooleano("¿Esta activo? (sí/no): ");
        return new Refugio(nombre, localidad, cod_refugio, activo);
    }

    public void mostrarRefugios(List<Refugio> refugios) {
        if (refugios.isEmpty()) {
            System.out.println("No hay refugios registradas.");
            return;
        }
        System.out.println("\n--- LISTADO DE REFUGIOS ---");
        //lo mostramos
        refugios.forEach(r -> System.out.println(" • " + r));
    }

    private String pedirCadena(String msg, int min, int max) {
        while (true) {
            System.out.print(msg);
            String entrada = sc.nextLine().trim();

            if (entrada.length() >= min && entrada.length() <= max) {
                return entrada;
            }

            if (min == max) {
                mostrarError("La longitud debe ser exactamente de " + min + " caracteres.");
            } else {
                mostrarError("La longitud debe estar entre " + min + " y " + max + " caracteres.");
            }
        }
    }

    private void mostrarError(String msg) {
        System.err.println(msg);
    }

    private boolean pedirBooleano(String msg) {
        while (true) {
            System.out.print(msg);
            String resp = sc.nextLine().trim().toLowerCase();
            if (resp.equals("si") || resp.equals("sí") || resp.equals("s")) {
                return true;
            }
            if (resp.equals("no") || resp.equals("n")) {
                return false;
            }
            System.out.println("Error: Responde 'sí' o 'no'.");
        }
    }
}
