public class VocalsMajuscules {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
        String resultat = "";
        if (!text.isBlank()) {
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    resultat += Character.toUpperCase(c);
                } else if (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {
                    resultat += c;
                } else {
                    resultat += Character.toLowerCase(c);
                }

            }
        }
        System.out.println(resultat);
    }
}
