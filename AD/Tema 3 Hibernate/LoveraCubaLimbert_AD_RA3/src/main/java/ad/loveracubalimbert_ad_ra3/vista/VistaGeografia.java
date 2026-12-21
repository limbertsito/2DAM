/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ad.loveracubalimbert_ad_ra3.vista;

import ad.loveracubalimbert_ad_ra3.modelo.Ciudad;
import ad.loveracubalimbert_ad_ra3.modelo.Pueblo;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author limbe
 */
public class VistaGeografia {

    private final Scanner sc = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n=== MENÚ GESTIÓN DE GEOGRAFÍA ===");
        System.out.println("1. Insertar una ciudad");
        System.out.println("2. Insertar un pueblo en una ciudad existente");
        System.out.println("3. Consultar todas las ciudades");
        System.out.println("4. Consultar los pueblos de una ciudad");
        System.out.println("5. Salir y cerrar recursos");
        System.out.print("Elige una opción: ");

        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // --- LECTURA DE DATOS DE CIUDAD ---
    public Ciudad pedirDatosCiudad() {
        System.out.println("\n--- DATOS DE LA NUEVA CIUDAD ---");
        String nombre = pedirCadena("Nombre de la ciudad: ", 1, 50); // Ajusta el 50 al length de tu @Column
        String provincia = pedirCadena("Provincia: ", 1, 50);
        String cp = pedirCadena("Código postal (exactamente 5 caracteres): ", 5, 5); // Mínimo 5, máximo 5
        int habitantes = pedirEnteroObligatorio("Habitantes: ");
        boolean capital = pedirBooleano("¿Es capital de provincia? (sí/no): ");

        //retorna el objeto instanciada
        return new Ciudad(nombre, provincia, cp, habitantes, capital);
    }

    // --- LECTURA DE DATOS DE PUEBLO ---
    public Pueblo pedirDatosPueblo() {
        System.out.println("\n--- DATOS DEL NUEVO PUEBLO ---");
        String nombre = pedirCadena("Nombre del pueblo: ", 1, 50); // Ajusta el 50 al length de tu @Column
        Integer habitantes = pedirEnteroOpcional("Habitantes (dejar vacío para null): ");
        Integer altitud = pedirEnteroOpcional("Altitud en metros (dejar vacío para null): ");
        LocalDate fecha = pedirFechaOpcional("Fecha fundación (AAAA-MM-DD, dejar vacío para null): ");

        return new Pueblo(nombre, habitantes, altitud, fecha);
    }

    //Pide el nombre de la ciudad necesario para asociar un pueblo o para hacer una búsqueda. 
    public String pedirNombreCiudad() {
        return pedirCadena("Introduce el nombre de la ciudad: ", 1, 50);
    }

    //==========================================================================
    // MÉTODOS PARA IMPRIMIR RESULTADOS EN PANTALLA
    /**
     * Recibe la lista de ciudades devuelta por la HQL del DAO y la imprime
     * bonita.
     */
    public void mostrarCiudades(List<Ciudad> ciudades) {
        if (ciudades.isEmpty()) {
            System.out.println("No hay ciudades registradas.");
            return;
        }
        System.out.println("\n--- LISTADO DE CIUDADES ---");
        //lo mostramos
        ciudades.forEach(c -> System.out.println(" • " + c));
    }

    /**
     * Recibe la lista de pueblos devuelta por la consulta HQL filtrada por
     * ciudad.
     */
    public void mostrarPueblos(List<Pueblo> pueblos, String ciudad) {
        if (pueblos.isEmpty()) {
            System.out.println("No hay pueblos registrados para la ciudad: " + ciudad);
            return;
        }
        System.out.println("\n--- PUEBLOS DE " + ciudad.toUpperCase() + " ---");
        pueblos.forEach(p -> System.out.println(" • " + p));
    }

    /**
     * Imprime un mensaje genérico (éxito, aviso o error).
     */
    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }

    public void mostrarError(String msg) {
        System.err.println(msg);
    }

    //===================================================================
// MÉTODOS AUXILIARES DE VALIDACIÓN  -> COPIA Y PEGA TAL CUAL
    // =========================================================================
    /**
     * Metodo para pedir una cadena con una longitud minima y una longitud
     * maxima
     *
     * @param msg
     * @param min
     * @param max
     * @return Cadena que se pide
     */
    public String pedirCadena(String msg, int min, int max) {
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

    /**
     * Pide una cadena opcional con una longitud mínima y máxima cuando el
     * usuario sí introduce texto. Si pulsa Enter vacío, devuelve null.
     *
     * @param msg Mensaje a mostrar.
     * @param min Longitud mínima si se introduce texto.
     * @param max Longitud máxima permitida.
     * @return Cadena válida o null si se deja vacío.
     */
    public String pedirCadenaOpcional(String msg, int min, int max) {
        while (true) {
            System.out.print(msg);
            String entrada = sc.nextLine().trim();

            if (entrada.isEmpty()) {
                return null;
            }

            if (entrada.length() >= min && entrada.length() <= max) {
                return entrada;
            }

            if (min == max) {
                mostrarError("La longitud debe ser exactamente de " + min + " caracteres (o pulsa Enter para dejarlo vacío).");
            } else {
                mostrarError("La longitud debe estar entre " + min + " y " + max + " caracteres (o pulsa Enter para dejarlo vacío).");
            }
        }
    }

    // Cumple el requisito del apartado 5 de la rúbrica (código con longitud exacta de 5)
    private String pedirCodigoPostal() {
        while (true) {
            System.out.print("Código postal (exactamente 5 caracteres): ");
            String cp = sc.nextLine().trim();
            if (cp.length() == 5) {
                return cp;
            }
            System.out.println("Error: El código postal debe tener exactamente 5 caracteres.");
        }
    }

    // Pide un entero obligatorio reintentando si no introduce un número válido
    private int pedirEnteroObligatorio(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ser un número entero.");
            }
        }
    }

    // Cumple el requisito de datos opcionales: 
    //si pulsa Enter sin escribir nada, guarda NULL en BD
    private Integer pedirEnteroOpcional(String msg) {
        System.out.print(msg);
        String entrada = sc.nextLine().trim();
        if (entrada.isEmpty()) {
            return null; // Devuelve NULL real de Java
        }
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Valor no válido, se asignará null.");
            return null;
        }
    }

    // Pide un booleano aceptando 'sí', 'si', 's', 'no', 'n'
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

    // Pide una fecha en formato YYYY-MM-DD. Si se deja vacía guarda NULL, si falla el formato avisa
    private LocalDate pedirFechaOpcional(String msg) {
        System.out.print(msg);
        String entrada = sc.nextLine().trim();
        if (entrada.isEmpty()) {
            return null; // Devuelve NULL si pulsa Intro
        }

        try {
            return LocalDate.parse(entrada); // Convierte texto "2024-05-15" a LocalDate
            // Si se exigiera una fecha no futura (y fuera opcional):
            //if (fechaAlta != null && fechaAlta.isAfter(java.time.LocalDate.now()))
            //{ throw new IllegalArgumentException("La fecha no puede ser futura."); }

        } catch (DateTimeParseException e) {
            System.out.println("Formato de fecha incorrecto (debe ser AAAA-MM-DD). Se asignará null.");
            return null;
        }
    }
//=======================================================

}
