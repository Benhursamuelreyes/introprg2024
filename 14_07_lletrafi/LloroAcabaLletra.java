public class LloroAcabaLletra {
    public static void main(String[] args) {
        String palabra = "";

        System.out.println("Paraula?");
        palabra = Entrada.readLine();

        while (!palabra.isBlank()) {
            char ultimaLletra = palabra.charAt(palabra.length() - 1);

            // Convertim a minúscula per fer la comprovació
            char ultimaMinuscula = Character.toLowerCase(ultimaLletra);

            // Comprovem si no és una vocal (a, e, i, o, u)
            if (ultimaMinuscula != 'a' && ultimaMinuscula != 'e' 
                    && ultimaMinuscula != 'i' && ultimaMinuscula != 'o' 
                    && ultimaMinuscula != 'u') {
                System.out.println("Repeteixo: " + palabra);
            }
            System.out.println("Paraula?");
            palabra = Entrada.readLine();
        }
        System.out.println("Adéu");
    }
}