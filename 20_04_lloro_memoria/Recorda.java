/*
 * En aquesta ocasió hauràs d'implementar una versió del lloro amb memòria. És a dir, el 
 * lloro serà capaç de guardar totes les frases que rebi per entrada estàndard en un fitxer 
 * anomenat records.txt.
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Recorda {
    public static void main(String[] args) throws IOException {
        String cami = "records.txt";
        processaEntrada(cami);
        System.out.println("D'acord");
        mostraRecords(cami);
    }

    public static void mostraRecords(String cami) throws IOException {
        FileReader fileReader = new FileReader(cami);
        BufferedReader input = new BufferedReader(fileReader);
        while (true) {
            String llegir = input.readLine();
            if (llegir == null) break;
            System.out.println("El lloro recorda: " + llegir);
        }
        System.out.println("Adéu");
        input.close();
    }

    public static void processaEntrada(String cami) throws IOException {
        FileWriter fileWriter = new FileWriter(cami);
        BufferedWriter escribir = new BufferedWriter(fileWriter);
        int contador = 0;
        while (true) {
            System.out.println("El lloro pregunta paraula:");
            String text = Entrada.readLine();
            if (text.isEmpty()) {
                break;
            }
            if (contador == 0) {
                System.out.println("El lloro no recorda res");
                break;
            }
            System.out.println("El lloro registra: " + text);
            escribir.write(text);
            escribir.newLine();
            contador++;
        }

        escribir.close();
    }
}