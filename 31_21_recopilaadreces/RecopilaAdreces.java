/*Desenvolupa un programa que rebi un o més camins a fitxers per línia de comandes, i recopili les adreces de correu que hi trobi als fitxers que pugui llegir.

Finalment, el programa mostrarà les diferents adreces de correu recopilades, juntament amb el nom dels fitxers en que s'han trobat. Tan les adreces, com els fitxers apareixeran ordenats alfabèticament de manera creixent.

El programa, en cap moment abortarà per una excepció d'entrada/sortida, tant si un fitxer no existeix, o no es pot llegir. */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class RecopilaAdreces {
    public static void main(String[] args) {
        Recopilador recopilador = new Recopilador();
        for (String nomFitxer : args) {
            String contingut = llegeixFitxer(nomFitxer);
            if (contingut != null) {
                recopilador.processa(nomFitxer, contingut);
            }
        }
        mostraResultat(recopilador);
    }

    public static String llegeixFitxer(String nomFitxer) {
        FileReader fileReader;
        try {
            fileReader = new FileReader(nomFitxer);
            BufferedReader input;
            try {
                input = new BufferedReader(fileReader);
                StringBuilder sb = new StringBuilder();
                try {
                    String linia;
                    while ((linia = input.readLine()) != null) {
                        sb.append(linia).append('\n');
                    }
                    fileReader.close();
                    return sb.toString();

                } catch (IOException e) {
                    System.out.println("No s'ha pogut llegir el fitxer " + nomFitxer);
                    return null;
                }
            } catch (Exception e) {
                System.out.println("No s'ha pogut llegir el fitxer " + nomFitxer);

                return null;
            }

        } catch (Exception e) {
            System.out.println("No s'ha trobat el fitxer " + nomFitxer);
            return null;
        }

    }

    public static void mostraResultat(Recopilador recopilador) {
        List<Adressa> adreces = recopilador.getAdreces();
        if (adreces.isEmpty()) {
            System.out.println("No s'han trobat adreces");
            return;
        }
        for (Adressa addr : adreces) {
            System.out.println(addr);
            List<String> noms = recopilador.getNoms(addr);
            for (String nom : noms) {
                System.out.println("- " + nom);
            }
        }
    }
}