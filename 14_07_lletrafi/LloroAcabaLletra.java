public class LloroAcabaLletra {
    public static void main(String[] args) {
        String palabra = "";

        System.out.println("Paraula?");
        palabra = Entrada.readLine();

        while (!palabra.isBlank()) {
            char c = palabra.charAt(palabra.length() - 1);
            c = Character.toLowerCase(c);
            
            if (!((c == 'a') || (c == 'e') || (c == 'i') || (c == 'o') || (c == 'u'))) {
                System.out.println("Repeteixo: " + palabra);
            }
            System.out.println("Paraula?");
            palabra = Entrada.readLine();
        }
        System.out.println("Adéu");
    }
}