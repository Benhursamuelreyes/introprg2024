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
        String fitxer = "notes.csv";
        int numStudents = 0;
        FileReader fileReader = new FileReader(fitxer);
        BufferedReader input = new BufferedReader(fileReader);
        input.readLine();
        System.out.println("Càlcul de la mitjana de notes per 6 exàmens");
        while (true) {
            String linia = input.readLine();
            if (null == linia) break;
            String[] valorsString = linia.split(",");
            double suma = 0;
            int count = 0;
            for (int i = 1; i < valorsString.length; i++) {
                count++;
                if (valorsString[i].equals("NP")) continue;
                int numero = Integer.parseInt(valorsString[i]);
                suma += numero;
            }
            if (count > 0) { // Solo procesar si hay notas válidas
                double total = suma / count;
                System.out.printf("%s\t(%.2f)\n", valorsString[0], total);
                numStudents++;
            } 
        }
        if (numStudents == 0) {
            System.out.println("El fitxer notes.csv no conté cap nota.");
        }
        input.close();
    }
}
