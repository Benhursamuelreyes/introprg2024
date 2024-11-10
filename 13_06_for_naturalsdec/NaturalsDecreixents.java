/*
 * Crea una nova versió d'aquest exercici; aquest cop amb 
 * el bucle for.
 */

public class NaturalsDecreixents {
    public static void main(String[] args) {
        int valor = Integer.parseInt(args[0]);
        if (valor <= 0) {
            System.out.println("Cap valor decreixent entre " + valor + " i 1" );
        }
        
        for (int numero = valor; numero > 0; numero--) {
            System.out.println(numero);
        }
    }
}
