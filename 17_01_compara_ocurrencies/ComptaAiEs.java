/* programa que mostra quantes 'a's i 'e's té el text llegit per stdin */
public class ComptaAiEs {
    public static void main(String[] args) {
        System.out.println("Introdueix un text");
        String entrada = Entrada.readLine();
        comptaLletra(entrada, 'a');
        comptaLletra(entrada, 'e');
        comparaAiEs(entrada);
    }
    public static void comptaLletra(String text, char lletra) {
        int comptador = 0;
        for (int i=0; i < text.length(); i++) {
            if (text.charAt(i) == lletra) {
                comptador += 1;
            }
        }
        System.out.println("Nombre de '" + lletra + "'s: " + comptador);
    }
    // reemplazar comparaAiEs() por comparaOcurrencies().
    public static void comparaOcurrencies(String text, char lletra1, char lletra2) {
        for (int i=0; i < text.length(); i++) {
            if (text.charAt(i) == 'a') {
                lletra1 += 1;
            } else if (text.charAt(i) == 'e') {
                lletra2 += 1;
            }
        }
        if (lletra1 > lletra2) {
            System.out.println("Hi ha més 'a's que 'e's");
        } else if (lletra1 < lletra2) {
            System.out.println("Hi ha menys 'a's que 'e's");
        } else {
            System.out.println("Hi ha tantes 'a's com 'e's");
        }
    }

    public static void comparaAiEs(String text) {
        comparaOcurrencies(text, 'a', 'e');
    }
}