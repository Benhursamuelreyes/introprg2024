public class NomesLletres {
    public static void main(String[] args) {
        System.out.println("Text?");
        String Text = Entrada.readLine();
        String resultat = "";
        for (int i = 0; i < Text.length(); i++) {
            char c = Text.charAt(i);
            if (Character.isLetter(c)) {
                if (!resultat.isEmpty()) {
                    resultat += ", ";
                }
                resultat += c;
            }
        }
        System.out.println(resultat);
    }
}
