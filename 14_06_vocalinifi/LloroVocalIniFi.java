/*
 * Desenvolupa un nou "Lloro". En aquest cas li anomenaràs LloroVocalIniFi i només repetirà les 
 * paraules que iniciïn i finalitzin amb la mateixa vocal, independentment de si apareixen en 
 * majúscules o minúscules.
 */

public class LloroVocalIniFi {
    public static void main(String[] args) {
        String palabra = "";

        System.out.println("Paraula?");
        palabra = Entrada.readLine();

        while (!palabra.isBlank()) {
            char c = palabra.charAt(0);
            char c2 = palabra.charAt(palabra.length() - 1);
            c = Character.toLowerCase(c);
            c2 = Character.toLowerCase(c2);
            
            
            if ((c == 'a' && c2 == 'a') || (c == 'e' && c2 == 'e') || (c == 'i' && c2 == 'i') || (c == 'o' && c2 == 'o') || (c == 'u' && c2 == 'u')) {
                System.out.println("Repeteixo: " + palabra);
            }
            System.out.println("Paraula?");
            palabra = Entrada.readLine();
        }
        System.out.println("Adéu");
    }
}
