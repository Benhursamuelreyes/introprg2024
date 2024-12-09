public class ExtremsPermutats {
    public static void main(String[] args) {
        System.out.println("Ves introduïnt texts (finalitza amb INTRO sol)");
        String texto = Entrada.readLine();

        while (!texto.isBlank()) {
            if (texto.length() == 1) {
                texto = Entrada.readLine();
                continue;
            }
            String str = texto;
            if (str.length() >= 4) {
                char primera = Character.toUpperCase(str.charAt(0));
                char segona = Character.toUpperCase(str.charAt(1));
                char penultima = Character.toUpperCase(str.charAt(str.length() - 2));
                char ultima = Character.toUpperCase(str.charAt(str.length() - 1));


                if (Character.isLetter(primera) && Character.isLetter(segona) && 
                    Character.isLetter(penultima) && Character.isLetter(ultima)) {
                    if ((primera == penultima && segona == ultima) || 
                        (primera == ultima && segona == penultima)) {
                            System.out.println("Repeteix: " + texto);
                    } else {
                        System.out.println("Repeteix: " + texto);
                    }
                }
            }
            texto = Entrada.readLine();
        }
        System.out.println("Adéu");
    }
}
