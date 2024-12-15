/*
 * Desenvolupa un programa anomenat ComptaVocals que demani un text i compti quantes vocals 
 * conté.
 */

public class ComptaVocals {
    public static void main(String[] args) {
        String vocals = "aeiouàèéíïòóúüAEIOUÀÈÉÍÏÒÓÚÜ";
        int contador = 0;
        System.out.println("Text?");
        String text = Entrada.readLine();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (vocals.indexOf(c) != -1) {
                contador++;
            }
        }
        System.out.println(contador);
    }
}
