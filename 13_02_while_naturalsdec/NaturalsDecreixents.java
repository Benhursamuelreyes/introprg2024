/*
 * 
 */

public class NaturalsDecreixents {
    public static void main(String[] args) {
        int valor = Integer.parseInt(args[0]);
        int numero = valor;
        while (numero > 0) {
            System.out.println(numero);
            numero--;
        }
    }
}
