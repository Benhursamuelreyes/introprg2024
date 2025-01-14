/*
 * Desenvolupa una nova versió del programa del Lloro que, en aquest cas només repeteixi les 
 * paraules que comencen per una vocal en minúscules i s'aturi quan rebi una cadena en blanc.
 */

public class LloroVocalIniciFi {
    public static void main(String[] args) {
        String palabra = "";
        boolean esEspai = UtilitatsConfirmacio.respostaABoolean(palabra);

        System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
        palabra = Entrada.readLine();

        while (true) {
            if ((UtilString.esVocal(palabra.charAt(0)) || UtilString.esVocal(palabra.charAt(palabra.length() - 1)))) {
                System.out.println("El lloro diu: " + palabra);
            }

            if (palabra.isBlank()) {
                if (esEspai = true) {
                    System.out.println("El lloro demana confirmació per finalitzar");
                }
                break;
            }
            
            System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
            palabra = Entrada.readLine();
        }
        System.out.println("Adéu");
    }
}
