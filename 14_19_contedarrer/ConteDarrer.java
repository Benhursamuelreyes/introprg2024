public class ConteDarrer {
    public static void main(String[] args) {
        String textAnterior = null;
        String text;
        char contador = '\0';

        System.out.println("Introdueix texts (enter sol per finalitzar)");
        text = Entrada.readLine();
        
        while (!text.isBlank()) {
            text.toLowerCase(); //prohibit

            if (contador == '\0') {
                System.out.println("bé");
            } else {
                boolean trobat = false;
                for (int i =  0; i <= text.length(); i++) {
                    if (text.charAt(i) == contador) {
                        trobat = true;
                        break;
                    }
                }
                if (trobat) {
                    System.out.println("bé");
                    break;
                } else {
                    System.out.println("Adéu");
                    break;
                }
            }
            contador = text.charAt(text.length() - 1);
            text = Entrada.readLine();
        }
        System.out.println("Adéu");
    }
}
