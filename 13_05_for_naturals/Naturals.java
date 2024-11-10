/*
 * Crea una nova versió d'aquest exercici; aquest cop amb 
 * el bucle for.
 */

public class Naturals {
    public static void main(String[] args) {
        int valor = Integer.parseInt(args[0]);
        
        if (valor <= 0) {
            System.out.println("Cap valor creixent entre 1 i " + valor);
        }
        
        for (int numero = 1; numero <= valor; numero += 1) {
            System.out.println(numero);
        }
    }
}
