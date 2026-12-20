/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package geografia.vista;
import geografia.modelo.Ciudad;
import geografia.modelo.Pueblo;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class VistaGeografia {

    private Scanner teclado = new Scanner(System.in);

    // Muestra el menu principal y lee la opcion elegida
    public int mostrarMenu() {
        System.out.println("\n========== MENU GEOGRAFIA ==========");
        System.out.println("1. Insertar una ciudad");
        System.out.println("2. Insertar un pueblo en una ciudad existente");
        System.out.println("3. Consultar todas las ciudades");
        System.out.println("4. Consultar los pueblos de una ciudad");
        System.out.println("0. Salir");
        System.out.print("Elija una opcion: ");

        try {
            return Integer.parseInt(teclado.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1; // Valor no valido si el usuario escribe texto
        }
    }

    // Pide por teclado los datos completos para crear un objeto Ciudad
    public Ciudad pedirDatosCiudad() {
        System.out.println("\n--- DATOS DE LA NUEVA CIUDAD ---");

        System.out.print("Nombre: ");
        String nombre = teclado.nextLine().trim();

        System.out.print("Provincia: ");
        String provincia = teclado.nextLine().trim();

        System.out.print("Codigo Postal (5 caracteres): ");
        String cp = teclado.nextLine().trim();

        System.out.print("Numero de habitantes: ");
        int habitantes = Integer.parseInt(teclado.nextLine().trim());

        System.out.print("Es capital de provincia? (S/N): ");
        boolean capital = teclado.nextLine().trim().equalsIgnoreCase("S");

        return new Ciudad(nombre, provincia, cp, habitantes, capital);
    }

    // Pide por teclado los datos para un Pueblo (los opcionales admiten Enter)
    public Pueblo pedirDatosPueblo() {
        System.out.println("\n--- DATOS DEL NUEVO PUEBLO ---");

        System.out.print("Nombre del pueblo: ");
        String nombre = teclado.nextLine().trim();

        // Habitantes / opcional
        System.out.print("Habitantes (pulsa Enter para omitir): ");
        String habTexto = teclado.nextLine().trim();
        Integer habitantes = habTexto.isEmpty() ? null : Integer.parseInt(habTexto);

        // Altitud / opcionaal
        System.out.print("Altitud en metros (pulsa Enter para omitir): ");
        String altTexto = teclado.nextLine().trim();
        Integer altitud = altTexto.isEmpty() ? null : Integer.parseInt(altTexto);

        // Fecha de fundacion / opcionall
        System.out.print("Fecha fundacion (AAAA-MM-DD, pulsa Enter para omitir): ");
        String fechaTexto = teclado.nextLine().trim();
        LocalDate fecha = null;
        if (!fechaTexto.isEmpty()) {
            try {
                fecha = LocalDate.parse(fechaTexto);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de fecha invalido. Se guardara sin fecha.");
            }
        }

        return new Pueblo(nombre, habitantes, altitud, fecha);
    }

    // Pide el nombre de kla  simple 
    public String pedirNombreCiudad() {
        System.out.print("Introduce el nombre de la ciudad: ");
        return teclado.nextLine().trim();
    }

    // Muestra por pantalla la lista de ciudades recibida del Modelo
    public void mostrarCiudades(List<Ciudad> lista) {
        System.out.println("\n--- LISTADO DE CIUDADES ---");
        if (lista.isEmpty()) {
            System.out.println("No hay ciudades registradas en la base de datos.");
        } else {
            for (Ciudad c : lista) {
                System.out.println(" - " + c);
            }
        }
    }

    // Muestra por pantalla la lista de pueblos recibida del Modelo
    public void mostrarPueblos(List<Pueblo> lista, String ciudad) {
        System.out.println("\n--- PUEBLOS DE LA CIUDAD DE '" + ciudad + "' ---");
        if (lista.isEmpty()) {
            System.out.println("No se han encontrado pueblos para esa ciudad.");
        } else {
            for (Pueblo p : lista) {
                System.out.println(" - " + p);
            }
        }
    }

    // Muestra mensajes informativos o de aviso
    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
}
