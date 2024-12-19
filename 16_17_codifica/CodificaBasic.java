/*
 * Desenvolupa una nova versió de l'exercici que codificava un text.
 * La nova versió inclou una modificació respecte la versió inicial. En aquesta ocasió permetrà 
 * decidir quants caràcters s'incrementen
 */

public class CodificaBasic {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
        System.out.println("Quants?");
        int quants = Integer.parseInt(Entrada.readLine());
        if (quants < 0) {
            System.out.println("No s'accepten números negatius");
        } else {
            // Codifiquem el text
            codifica(text, quants);
        }
    }
    public static void codifica(String text, int quants){
        String codificat = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                codificat += (char) ('a' + (c - 'a' + quants) % 26);
            } else {
                codificat += c;
            }
        }
        System.out.println(codificat);
    }
}
