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
        // ARGUMENT opcional AMB EL NOMBRE DE NOTES
        int nNotes = 6;
        if (args.length > 1) {
            System.out.println("error");
            return;
        }
        if (args.length == 1) {
            String arg = args[0].trim();
            // Correcció: Només mostra l'error si NO és enter
            if (!esEnter(arg)) {
                System.out.println("Error: L'argument ha de ser un número enter positiu.");
                return;
            }
            nNotes = Integer.parseInt(arg);
            if (nNotes <= 1) {
                System.out.println("Com a mínim 2 exàmens.");
                return;
            }
        }
        String fitxer = "notes.csv";
        int numAlumnes = 0;
        FileReader fileReader = new FileReader(fitxer);
        BufferedReader input = new BufferedReader(fileReader);
        input.readLine(); // Saltar la primera línia (capçalera)
        System.out.println("Càlcul de la mitjana de notes per " + nNotes + " exàmens");
        while (true) {
            String linia = input.readLine();
            if (linia == null) break;
            linia = linia.trim(); 
            if (linia.isEmpty()) continue;
            String[] valorsString = linia.split(",");
            if (valorsString.length < 2) {
                double total = 0.0;
                System.out.printf("%s (%.2f)\n", valorsString[0], total);
                numAlumnes++;
                continue;
            }
            if (valorsString[0].trim().isEmpty()) continue;
            String nom = valorsString[0].trim();
            double suma = 0;
            int numNotesReal = 0;
            // Comença a llegir les notes des de la segona posició
            for (int i = 1; i < Math.min(valorsString.length, nNotes + 1); i++) {
                String nota = valorsString[i].trim();
                if (nota.equals("NP") || nota.isEmpty()) continue;
                if (!esEnter(nota)) {
                    System.out.println("Error: Format de nota invàlid per a l'alumne " + nom);
                    return;
                }
                int numero = Integer.parseInt(nota);
                suma += numero;
                numNotesReal++; // Només compta si hi ha nota
            }
            // Només divideix per les notes reals
            double total = (numNotesReal > 0) ? suma / numNotesReal : 0.0;
            String indicador = (numNotesReal < nNotes) ? "→ " : "   ";
            System.out.printf("%s%s (%.2f)%n", indicador, nom, total);
            numAlumnes++;
        }
        if (numAlumnes == 0) {
            System.out.println("El fitxer " + fitxer + " no conté cap nota.");
        }
        input.close();
    }
    public static boolean esEnter(String entrada) {
        if (entrada == null || entrada.isEmpty()) {
            return false;
        }
        int inici = 0;
        char primerCaracter = entrada.charAt(0);
        if (primerCaracter == '+' || primerCaracter == '-') {
            inici = 1;
            if (entrada.length() == 1) {
                return false;
            }
        }
        for (int i = inici; i < entrada.length(); i++) {
            if (!Character.isDigit(entrada.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
 