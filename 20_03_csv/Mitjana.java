/*
 * En aquest exercici desenvoluparàs un programa que calcularà la nota mitjana dels estudiants que contingui el 
 * fitxer de text notes.csv, que presenta el format que apareix a l'exemple anterior, encara que possiblement amb 
 * més o menys estudiants i notes.
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Mitjana {
    public static void main(String[] args) throws IOException {

        int nNotes = 6;
        if (args.length > 1) {
            System.out.println("error");
            return;
        }
        if (args.length == 1) {
            String arg = args[0].trim();
            if (esEnter(arg)) {
                int argValue = Integer.parseInt(arg);
                if (argValue < 2) {
                    System.out.println("Com a mínim 2 exàmens.");
                    return;
                } else {
                    nNotes = argValue;
                    String fitxer = "notes.csv";
                    int numAlumnes = 0;
                    FileReader fileReader = new FileReader(fitxer);
                    BufferedReader input = new BufferedReader(fileReader);
                    input.readLine();
                    System.out.println("Càlcul de la mitjana de notes per " + nNotes + " exàmens");
                    while (true) {
                        String linia = input.readLine();
                        if (null == linia)
                            break;
                        linia = linia.trim();
                        if (linia.isEmpty())
                            continue;
                        String[] valorsString = linia.split(",");
                        if (valorsString.length < 2) {
                            double total = 0.0;
                            System.out.printf("%s (%.2f)\n", valorsString[0], total);
                            numAlumnes++;
                            continue;
                        }
                        if (valorsString[0].trim().isEmpty())
                            continue;
                        String nom = valorsString[0].trim();
                        double suma = 0;
                        for (int i = 1; i < Math.min(valorsString.length, nNotes + 1); i++) {
                            String nota = valorsString[i].trim();
                            if (valorsString[i].equals("NP") || valorsString[i].isEmpty())
                                continue;
                            int numero = Integer.parseInt(nota);
                            suma += numero;
                        }
                        double total = suma / nNotes;
                        System.out.printf("%s (%.2f)\n", nom, total);
                        numAlumnes++;
                    }
                    if (numAlumnes == 0) {
                        System.out.println("El fitxer " + fitxer + " no conté cap nota.");
                    }
                    input.close();
                }
            }
        }
    }

    public static boolean esEnter(String endrada) {
        if (endrada == null || endrada.isEmpty())
            return false;

        for (int i = 0; i < endrada.length(); i++) {
            if (!Character.isDigit(endrada.charAt(i))) {
                return false;
            }
        }

        // Asegurarse de que el número sea mayor que cero
        return Integer.parseInt(endrada) > 0;
    }
}