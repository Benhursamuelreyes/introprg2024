/*
 * Desenvolupa una nova versió de l'exercici que analitzava un caràcter.
 * La nova versió tindrà el mateix comportament que l'original però el codi serà diferent:
 */

public class AnalitzaCaracter {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();

        if (text.isEmpty()) {
            System.out.println("Text buit");
            return;
        }

        System.out.println("Posició?");
        String posicioInput = Entrada.readLine();

        boolean esEnter = true;
        for (int i = 0; i < posicioInput.length(); i++) {
            char c = posicioInput.charAt(i);
            if (!Character.isDigit(c) && c != '-') {
                esEnter = false;
                break;
            }
        }
        if (!esEnter || posicioInput.equals("-")) {
            System.out.println("La posició ha de ser un nombre enter.");
            return;
        }

        int posicio = Integer.parseInt(posicioInput);

        int longitud = text.length();
        if (posicio < 0) {
            posicio = (longitud + posicio) % longitud;
        } else {
            posicio = posicio % longitud;
        }

        char caracter = text.charAt(posicio);

        analitzaCaracter(caracter);
    }

    public static void analitzaCaracter(char caracter) {
        // Determina la categoria del caràcter
        if (Character.isUpperCase(caracter)) {
            System.out.println("'" + caracter + "' és una lletra majúscula");
        } else if (Character.isLowerCase(caracter)) {
            System.out.println("'" + caracter + "' és una lletra minúscula");
        } else if (Character.isDigit(caracter)) {
            System.out.println("'" + caracter + "' és un dígit");
        } else {
            System.out.println("'" + caracter + "' és una altra cosa");
        }
    }
}
