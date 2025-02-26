/*
 * En aquest exercici desenvoluparàs un programa que calcularà la nota mitjana dels estudiants que contingui el 
 * fitxer de text notes.csv, que presenta el format que apareix a l'exemple anterior, encara que possiblement amb 
 * més o menys estudiants i notes.
 */

import static java.lang.Integer.parseInt;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Mitjana {
    public static void main(String[] args) throws IOException {
        //ARGUMENT opcional AMB EL NOMBRE DE NOTES
        int nNotes = 6;
        if (args.length > 1) {
            System.out.println("error");
            return;
         }
        if (args.length == 1) {
            String arg = args[0].trim();
            if (esEnter(arg)) {
                System.out.println("Error: L'argument ha de ser un número enter positiu.");
                return;
            }
            nNotes = parseInt(arg);
            if (nNotes <= 1) {
                System.out.println("Com a mínim 2 exàmens.");
                return;
            }
        }
        String fitxer = "notes.csv";
        int numAlumnes = 0;
        FileReader fileReader = new FileReader(fitxer);
        BufferedReader input = new BufferedReader(fileReader);
        input.readLine();
        System.out.println("Càlcul de la mitjana de notes per " + nNotes + " exàmens");
        while (true) {
            String linia = input.readLine();
            if (null == linia) break;
            linia = linia.trim(); 
            if (linia.isEmpty()) continue;
            String[] valorsString = linia.split(",");
            if (valorsString.length < 2 ) {
                double total = 0.0;
                System.out.printf("%s (%.2f)\n", valorsString[0], total);
                numAlumnes++;
                continue;
            }
            if (valorsString[0].trim().isEmpty()) continue;
            String nom = valorsString[0].trim();
            double suma = 0;
            for (int i = 1; i < Math.min(valorsString.length, nNotes  + 1); i++) {
                String nota = valorsString[i].trim();
                if (valorsString[i].equals("NP") || valorsString[i].isEmpty()) continue;
                int numero = parseInt(nota);
                suma += numero;
            }
            double total = (nNotes > 0) ? suma / nNotes : 0.0;
            System.out.printf("%s (%.2f)\n", nom, total);
            numAlumnes++;
        }
        if (numAlumnes == 0) {
            System.out.println("El fitxer " + fitxer + " no conté cap nota.");
        }
        input.close();
    }
    public static boolean esEnter(String entrada) {
        if (entrada == null) {
            return false;
        }
        if (entrada.isEmpty()) {
            return false;
        }
        int inicio = 0;
        char primerCaracter = entrada.charAt(0);
        if (primerCaracter == '+' || primerCaracter == '-') {
            inicio = 1;
            //signe sense digits? "+" o "-"?
            if (entrada.equals("+") || entrada.equals("-")) {
                return false;
            }
        }
        for (int i = inicio; i < entrada.length(); i++) {
            if (!Character.isDigit(entrada.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}