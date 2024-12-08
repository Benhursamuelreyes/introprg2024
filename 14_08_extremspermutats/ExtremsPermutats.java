public class ExtremsPermutats {
    public static void main(String[] args) {
        System.out.println("Ves introduïnt texts (finalitza amb INTRO sol)");
        String texto = Entrada.readLine();

        while (!texto.isBlank()) {
            if (texto.length() >= 4) {
                char primera = texto.charAt(0);
                char segona = texto.charAt(1);
                char penultima = texto.charAt(texto.length() - 2);
                char ultima = texto.charAt(texto.length() - 1);

                if ((primera == penultima && segona == ultima) || 
                    (primera == ultima && segona == penultima)) {
                    System.out.println("Repeteix: " + texto);
                } else {
                    System.out.println("(rar)");
                }
            } else {
                System.out.println("(rar)");
            }
            texto = Entrada.readLine();
        }
        System.out.println("Adéu");
    }
}
