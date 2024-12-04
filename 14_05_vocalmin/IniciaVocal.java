/*
 * Desenvolupa una nova versió del programa del Lloro que, en aquest cas només repeteixi les 
 * paraules que comencen per una vocal en minúscules i s'aturi quan rebi una cadena en blanc.
 */

public class IniciaVocal {
    public static void main(String[] args) {
        String palabra = "";

        System.out.println("El lloro pregunta paraula que comenci amb vocal en minúscules");
        palabra = Entrada.readLine();

        while (!palabra.isBlank()) {
            char c = palabra.charAt(0);
            
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                System.out.println("El lloro diu: " + palabra);
            }
            System.out.println("El lloro pregunta paraula que comenci amb vocal en minúscules");
            palabra = Entrada.readLine();
        }
        System.out.println("Adéu");
    }
}
