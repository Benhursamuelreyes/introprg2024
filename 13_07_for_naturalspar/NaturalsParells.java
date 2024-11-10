/*
 * 
 */

public class NaturalsParells {
    public static void main(String[] args) {
        int valor = Integer.parseInt(args[0]);
        if (valor <= 0) {
            System.out.println("Cap valor parell creixent entre 1 i " + valor);
        }
        for (int numero = 2; numero <= valor; numero += 2) {
            System.out.println(numero);
        }
    }
}
