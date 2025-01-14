/*
 * En diferents exercicis ens hem trobat la necessitat de distingir si un caràcter és o no una 
 * vocal. Ara que ja coneixem les funcions, podem definir la nostra funció esVocal() que rebi 
 * un caràcter i retorni un booleà indicant si el caràcter correspon o no amb una vocal.
 */

 public class LloroVocalIniciFi {
    public static void main(String[] args) {
        System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
        String palabra = Entrada.readLine();

        while (!palabra.isBlank()) {
            if (UtilString.esVocal(palabra.charAt(0)) || UtilString.esVocal(palabra.charAt(palabra.length() - 1))) {
                System.out.println("El lloro diu: " + palabra);
            }

            System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
            palabra = Entrada.readLine();
        }

        System.out.println("El lloro demana confirmació per finalitzar");
        String confirmacio = Entrada.readLine();
        if (UtilitatsConfirmacio.respostaABoolean(confirmacio)) {
            System.out.println("Adéu");
        } else {
            System.out.println("El lloro demana paraula amb vocal a l'inici o/i final");
        }
    }
}
