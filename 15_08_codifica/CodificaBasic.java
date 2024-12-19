public class CodificaBasic {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
        String codificat = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            codificat += (c >= 'a' && c <= 'z') ? (c == 'z' ? 'a' : (char) (c + 1)) : c;
        }
        System.out.println(codificat);
    }
}
