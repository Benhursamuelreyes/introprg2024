/*
 * Desarrolla un programa que vaya pidiendo enteros
 * positivos y que, en el momento que reciba uno negativo,
 * muestre el número de valores pares introducidos y
 * finalice la ejecución
 */

public class QuantsParells {
    public static void main(String[] args) {
        int num = 0;
        int contador = 0;

        System.out.println("Introdueix un valor");
        num = Integer.parseInt(Entrada.readLine());

        while (num >= 0) {
            if (num % 2 == 0) {
                contador++;
            }
            System.out.println("Introdueix un valor");
            num = Integer.parseInt(Entrada.readLine());
        }
        System.out.println("Nombre de parells introduïts: " + contador);
    }
}