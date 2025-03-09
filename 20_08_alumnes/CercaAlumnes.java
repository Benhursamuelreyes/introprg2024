/*
 * En aquest exercici acabarem de completar algunes de les funcions associades al tipus 
 * Alumne que hem definit als continguts.
 */

import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;

public class CercaAlumnes {

    static class Alumne {
        String nom;
        String email;
        int edat;
        boolean esOient;
        int[] notes;
    }

    public static Alumne construeixAlumne(String nom, String email,
                                          int edat, boolean esOient,
                                          int[] notes) {
        Alumne alumne = new Alumne();
        alumne.nom = nom;
        alumne.email = email;
        alumne.edat = edat;
        alumne.esOient = esOient;
        alumne.notes = notes;
        return alumne;
    }

    public static void mostraAlumne(Alumne alumne) {
        System.out.println("Alumne: " + alumne.nom);
        System.out.println(" - email: " + alumne.email);
        System.out.println(" - edat: " + alumne.edat);
        System.out.println(" - és oïent: " + (alumne.esOient ? "Sí" : "No"));
        System.out.println(" - notes: " + notesACsv(alumne.notes));
    }

    public static String alumneAString(Alumne alumne) {
        return String.format(
                "Alumne(nom: \"%s\", email: \"%s\", " +
                "edat: %d, esOient: %b, notes: {%s})",
                alumne.nom, alumne.email, alumne.edat, alumne.esOient,
                notesACsv(alumne.notes));
    }

    // converteix un array de notes a CSV
    // Té en compte els valors NP com a -1
    public static String notesACsv(int[] notes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < notes.length; i++) {
            if (i > 0) sb.append(",");
            if (notes[i] == -1) {
                sb.append("NP");
            } else {
                sb.append(notes[i]);
            }
        }
        return sb.toString();
    }

    public static String alumneACsv(Alumne alumne) {
        return String.format("%s,%s,%d,%b,%s",
                alumne.nom, alumne.email, alumne.edat, alumne.esOient,
                notesACsv(alumne.notes));
    }

    public static Alumne csvAAlumne(String csv) {
        String[] parts = csv.split(",");
        String nom = parts[0];
        String email = parts[1];
        int edat = Integer.parseInt(parts[2]);
        boolean esOient = Boolean.parseBoolean(parts[3]);
        int[] notes = new int[parts.length - 4];
        for (int i = 4; i < parts.length; i++) {
            if (parts[i].equals("NP")) {
                notes[i - 4] = -1;
            } else {
                notes[i - 4] = Integer.parseInt(parts[i]);
            }
        }
        return construeixAlumne(nom, email, edat, esOient, notes);
    }

    public static void main(String[] args) throws IOException {
        // Assegura que hi ha el criteri de cerca
        if (args.length == 0) {
            System.out.println("Cal indicar un criteri de cerca.");
            return;
        }
        String criteri = args[0].toLowerCase();

        // Obrir el fitxer i ignorar la línia de capçaleres
        BufferedReader reader = new BufferedReader(new FileReader("alumnes.csv"));
        reader.readLine(); // Ignora la primera línia (capçaleres)

        String line;
        boolean trobat = false;
        while ((line = reader.readLine()) != null) {
            Alumne alumne = csvAAlumne(line);
            String nom = alumne.nom.toLowerCase();
            String email = alumne.email.split("@")[0].toLowerCase();

            // Comprova si el criteri de cerca es troba dins del nom o el email
            if (nom.contains(criteri) || email.contains(criteri)) {
                mostraAlumne(alumne);
                trobat = true;
            }
        }

        if (!trobat) {
            System.out.println("No s'ha trobat cap alumne amb el criteri de cerca: " + criteri);
        }

        reader.close();
    }
}