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
        FileReader fileReader = new FileReader(fitxer);
        BufferedReader input = new BufferedReader(fileReader);
        input.readLine();
        while (true) {
            String linia = input.readLine();
            if (null == linia) break;
            String[] valorsString = linia.split(",");
            double suma = 0;
            int count = 0;
            for (int i = 1; i < valorsString.length; i++) {
                if (valorsString[i].equals("NP")) continue;
                int numero = Integer.parseInt(valorsString[i]);
                suma += numero;
                count++;
            }
            double total = (count > 0) ? suma / count : 0;
            System.out.println("Càlcul de la mitjana de notes per " + count + " exàmens");
            System.out.printf("%s (%.2f)\n", valorsString[0], total);
        }
        input.close();
    }
}
