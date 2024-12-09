public class ConteDarrer {
    public static void main(String[] args) {
        String textAnterior = null;
        String textActual;

        System.out.println("Introdueix texts (enter sol per finalitzar)");
        textActual = Entrada.readLine();
        while (!textActual.isBlank()) {
            if (textAnterior != null) {
            char darrerCaractereAnterior = textAnterior.charAt(textAnterior.length() - 1);
            boolean contéCaractere = false; for (int i = 0; i < textActual.length(); i++) {
                if (textActual.charAt(i) == darrerCaractereAnterior) {
                    contéCaractere = true; 
                    break;
                    }
                }
            }
            textAnterior = textActual;
            System.out.println("bé");
        }
        System.out.println("Adéu");
    }
}
