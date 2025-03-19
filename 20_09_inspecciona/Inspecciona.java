/*
 * Desenvolupa un programa que consideri els arguments de línia de comanda com si fossin
 * camins del sistema de fitxer.
 */

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class Inspecciona {
    public static void main(String[] args) throws IOException {
        for (String arg : args) {
            System.out.println("Processant argument: " + arg);
            String text =  "Processant argument: " + arg;
            for (int i = 0; i < text.length(); i++) {
                System.out.print("=");
            }
            System.out.println();
            File fitxer = new File(arg);
            if (!fitxer.exists()) {
                System.out.println("No trobat\n");
                continue;
            }
            System.out.print(getPermissions(fitxer) + " ");
            if (fitxer.isDirectory()) {
                System.out.print("directori");
                String[] contents = fitxer.list();
                if (contents != null && contents.length > 0) {
                    Arrays.sort(contents);
                    System.out.println(" que conté: " + String.join(", ", contents));
                } else {
                    System.out.println(" buit");
                }
            } else {
                System.out.print("fitxer");
                if (fitxer.length() == 0) {
                    System.out.println(" buit");
                } else {
                    System.out.println(" de mida en bytes: " + fitxer.length());
                    if (fitxer.canRead() && (arg.endsWith(".java") || arg.endsWith(".txt"))) {
                        System.out.println("Amb els continguts:");
                        if (fitxer.length() > 0) {
                            BufferedReader input = new BufferedReader(new FileReader(fitxer));
                            String linea;
                            while ((linea = input.readLine()) != null) {
                                System.out.println("|" + linea + "|");
                            }
                            input.close();
                        } else if (fitxer.length() == 0) {
                            System.out.println("buit");
                        }
                    }
                }
            }
            System.out.println();
        }
    }

    private static String getPermissions(File fitxer) {
        String permis = "";
        permis += fitxer.canRead() ? "r" : "-";
        permis += fitxer.canWrite() ? "w" : "-";
        permis += fitxer.canExecute() ? "x" : "-";
        return permis;
    }
}