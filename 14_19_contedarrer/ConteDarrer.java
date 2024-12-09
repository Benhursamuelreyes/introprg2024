public class ConteDarrer {
    public static void main(String[] args) {

        System.out.println("Introdueix texts (enter sol per finalitzar)");
        String text = Entrada.readLine();
        char darrerCaracter = '\0';
        while (!text.isBlank()) {
            if (darrerCaracter == '\0') {
                System.out.println("bé");
            } else {
                boolean trobat = false;

                for (int i = 0; i < text.length(); i++) {
                    if (text.charAt(i) == darrerCaracter) {
                        trobat = true;
                        break;
                    }
                }
                if (trobat) {
                    System.out.println("bé");
                } else {
                    System.out.println("Adéu");
                    break;
                }
                darrerCaracter = text.charAt(text.length() - 1);
            }
            text = Entrada.readLine();
        }
        if (text.isBlank()) {
            System.out.println("Adéu");
        }
    }
}
