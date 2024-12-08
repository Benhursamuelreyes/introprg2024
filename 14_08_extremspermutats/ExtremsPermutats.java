public class ExtremsPermutats {
    public static void main(String[] args) {
        System.out.println("Ves introduïnt texts (finalitza amb INTRO sol)");
        String texto = Entrada.readLine();

        while (!texto.isBlank()) {
            if (texto.length() == 1) {
                texto = Entrada.readLine();
                continue;
            }
            String str = texto.toLowerCase();
            if (str.length() >= 4) {
                char primera = str.charAt(0);
                char segona = str.charAt(1);
                char penultima = str.charAt(str.length() - 2);
                char ultima = str.charAt(str.length() - 1);

                if ((primera == penultima && segona == ultima) || 
                    (primera == ultima && segona == penultima)) {
                    System.out.println("Repeteix: " + texto);
                } else {
                    System.out.println("(rar)");
                }
            } else {
                System.out.println("Repeteix: " + texto);
            }
            texto = Entrada.readLine();
        }
        System.out.println("Adéu");
    }
}
