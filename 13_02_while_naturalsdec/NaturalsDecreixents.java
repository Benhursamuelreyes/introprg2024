/*
 * Crea una nova versió de l'exercici anterior. Aquest 
 * cop, el programa es dirà NaturalsDecreixents i, en 
 * comptes de mostrar els nombres de manera creixent, o 
 * farà decreixentment.
 */

public class NaturalsDecreixents {
    public static void main(String[] args) {
        int valor = Integer.parseInt(args[0]);
        if (valor <= 0) {
            System.out.println("Cap valor decreixent entre " + valor + " i 1" );
        }
        int numero = valor;
        while (numero > 0) {
            System.out.println(numero);
            numero--;
        }
    }
}
