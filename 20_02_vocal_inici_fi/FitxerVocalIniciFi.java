/*
 * Desenvoluparem un programa anomenat FitxerVocalIniciFi que farà servir una estructura molt similar, per 
 * mostrar totes les línies d'un fitxer de text anomenat frases.txt que comencin o acabin en vocal catalana.
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FitxerVocalIniciFi {
    public static void main(String[] args) throws IOException {
        String fitxer = "frases.txt";
        FileReader fileReader = new FileReader(fitxer);
        BufferedReader input = new BufferedReader(fileReader);
        while (true) {
            String linea = input.readLine();
            if (null == linea) break;
            //mirar si es paraula que comença o acaba en vocal
            if (UtilString.esVocal( linea.charAt(0)) || UtilString.esVocal(linea.charAt(linea.length() - 1))) {
                System.out.println(linea);
            }
        }
        input.close();
    }
}
