public class Subcadenes {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
        String textNormalitzada = normalizeText(text);
        mostraSubcadenes(textNormalitzada);
    }
    
    public static String normalizeText(String text) {
        if (text.isEmpty()) {
            return "";
        }
        char firstChar = text.charAt(0);
        if (Character.isLetter(firstChar)) {
            return Character.toLowerCase(firstChar) + normalizeText(text.substring(1));
        } else {
            return normalizeText(text.substring(1));
        }
    }

    public static void mostraSubcadenes(String text) {
        if (text.length() <= 1) {
            // Cas base: si la cadena tiene longitud <= 1, la mostramos directamente
            if (!text.isEmpty()) {
                System.out.printf("%4d: %s%n", text.length(), text);
            }
        } else {
            // Dividimos la cadena en dos mitades
            int mid = text.length() / 2;
            String leftHalf = text.substring(0, mid);
            String rightHalf = text.substring(mid);

            // Paso recursivo: primero mostramos las subcadenas de la primera mitad
            mostraSubcadenes(leftHalf);

            // Luego mostramos la cadena completa
            System.out.printf("%4d: %s%n", text.length(), text);

            // Finalmente mostramos las subcadenas de la segunda mitad
            mostraSubcadenes(rightHalf);
        }
    }
}
