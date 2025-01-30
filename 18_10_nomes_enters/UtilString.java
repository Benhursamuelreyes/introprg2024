public record UtilString() {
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
