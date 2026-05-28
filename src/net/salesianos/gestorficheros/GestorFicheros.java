package net.salesianos.gestorficheros;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class GestorFicheros {

    private static final String FICHERO = "investigadores.txt";

    public static void guardarDatos(String linea) {
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(new FileWriter(FICHERO, true));
            bw.write(linea);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        } finally {
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException e) {
                    System.out.println("Error cerrando el fichero");
                }
            }
        }
    }

    public static void mostrarDatos() {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(FICHERO));
            String linea;
            System.out.println("-- Investigadores guardados --");
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split("\\|");
                if (partes.length == 4) {
                    System.out.println("Tipo: " + partes[0] + " | Nombre: " + partes[1]
                            + " | Especialidad: " + partes[2] + " | Sueldo: " + partes[3] + " euros");
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Todavia no hay investigadores guardados");
        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    System.out.println("Error cerrando el fichero");
                }
            }
        }
    }
}
