public class UtilString {
    public static String entreComes(int[] valors, char separador) {
        if (valors.length == 0) {
            return "";
        }
        String resultat = "";
        for (int i = 0; i < valors.length; i++) {
            resultat += valors[i];
            if (i < valors.length - 1) {
                resultat += (separador + " ");
            }
        }
        return resultat;
    }
    public static boolean esEnter(String entrada) {
        if (entrada == null) {
            return false;
        }
        if (entrada.isEmpty()) {
            return false;
        }
        int inicio = 0;
        char primerCaracter = entrada.charAt(0);
        if (primerCaracter == '+' || primerCaracter == '-') {
            inicio = 1;
            //signe sense digits? "+" o "-"?
            if (entrada.equals("+") || entrada.equals("-")) {
                return false;
            }
        }
        for (int i = inicio; i < entrada.length(); i++) {
            if (!Character.isDigit(entrada.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
