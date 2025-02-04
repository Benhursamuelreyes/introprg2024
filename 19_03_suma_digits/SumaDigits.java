/* 
 * Desenvolupa un programa que demani un text i mostri la suma dels dígits que conté.
 * Per fer aquest programa, completa la següent plantilla on no pots afegir cap iterador
 * for/while
 */
public class SumaDigits {
    public static void main(String[] args){
        System.out.println("Text?");
        String text = Entrada.readLine();
        int nombres = sumaDigits(text);
        System.out.println(nombres);
    }

    // suma els nombres i els retorna concatenats
    public static int sumaDigits(String text) {
        // cas base
        if (text.isEmpty()) {
            return 0;
        }

        // tracta pas actual
        int valorDigitActual = 0;
        char primer = text.charAt(0);
        if (Character.isDigit(primer)) {
            valorDigitActual = primer - '0';
        
        }

        // tracta pas recursiu 
        String restaText = text.substring(1);
        int valorRestaText = sumaDigits(restaText);
    

        // composa resultat
        return valorDigitActual + valorRestaText;
    }
}