public class Subcadenes {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
        String textNormalitzada = normalitzaCadena(text);
        System.out.printf("%4d: %s%n", textNormalitzada.length(), textNormalitzada);
    }

    public static String normalitzaCadena(String text) {
        
        // cas base
        if (text.isEmpty()) {
            return "";
        }

        // tracta pas actual
        char primer = text.charAt(0);
        String resultat = "";
        if (Character.isLetter(primer)) {
            resultat += primer;
        }

        // tracta pas recursiu
        resultat += normalitzaCadena(text.substring(1));

        return resultat;
    }
}
