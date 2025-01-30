public class SumaEnters {
    public static int quantsEnters(String[] valors) {
        int cont = 0;
        for (int i = 0; i < valors.length; i++) {
            if (esEnter(valors[i])) {
                cont++;
            }
        }
        return cont;
    }
    public static int[] filtraEnters(String[] valors) {
        int mida = quantsEnters(valors);
        int[] enters = new int[mida];
        int index = 0;
        for (int i = 0; i < valors.length; i++) {
            if (esEnter(valors[i])) {
                enters[index] = Integer.parseInt(valors[i]);
                index++;
            }
        }
        return enters;
    }
    public static int sumaEnters(int[] valors){
        int suma = 0;
        for (int i = 0; i < valors.length; i++) {
            suma += valors[i];
        }
        return suma;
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
    public static void main(String[] args) {
        int[] enters = filtraEnters(args);
        int suma = sumaEnters(enters);
        System.out.println(suma);
    }
}
