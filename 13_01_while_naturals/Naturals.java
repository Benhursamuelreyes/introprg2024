/*
 * 
 */

public class Naturals {
    public static void main(String[] args) {
        int valor = Integer.parseInt(args[0]);
        int numero = 1;
        while (numero <= valor) {
            System.out.println(numero);
            numero = numero + 1;
        }
    }
}
