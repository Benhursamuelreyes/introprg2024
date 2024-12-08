/*
 * Desenvolupa un programa anomenat Parentitza que demani un text i mostri cada lletra entre 
 * parèntesis
 */

public class Parentitza {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
        String resultat = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                resultat += "(" + c + ")";
            } else {
                resultat += c;
            }
        }
        System.out.println(resultat);
    }
}
