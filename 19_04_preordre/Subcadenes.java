public class Subcadenes {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
        String textNormalitzada = normalitzaCadena(text);
        System.out.printf("%4d: %s%n", textNormalitzada.length(), textNormalitzada);
        mostraSubcadenes(textNormalitzada);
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

    public static void mostraSubcadenes(String text) {
        if (text.length() <= 1) {
            // Cas base: si la cadena és d'una sola lletra, la mostram
            if (!text.isEmpty()) {
                System.out.printf("%4d: %s%n", text.length(), text);
            }
        } else {
            // Mostram la cadena sencera
            System.out.printf("%4d: %s%n", text.length(), text);

            // Dividim la cadena en dues parts
            int meitat = text.length() / 2;
            String primeraMeitat = text.substring(0, meitat);
            String resta = text.substring(meitat);

            // Crida recursiva per la primera meitat
            mostraSubcadenes(primeraMeitat);

            // Crida recursiva per la resta de la cadena
            mostraSubcadenes(resta);
        }
    }
}
