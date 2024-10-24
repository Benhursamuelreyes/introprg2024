/*
 * Desarrolla un programa llamado TrobaMaxim, que vaya
 * pidiendo enteros positivos y que, en el momento que 
 * reciba uno negativo, muestre el valor máximo positivo 
 * introducido y finalice la ejecución.
 */

public class TrobaMaxim {
    public static void main(String[] args) {
        int valorActual = 0;
        int valorNou = 0;

        System.out.println("Introdueix un valor");
        valorActual = Integer.parseInt(Entrada.readLine());

        while (valorActual >= 0) {
            if (valorActual > valorNou) {
                valorNou = valorActual;
            } else if (valorActual < valorNou) {
                valorNou = valorActual;
            }

            System.out.println("Introdueix un valor");
            valorActual = Integer.parseInt(Entrada.readLine());
        }
        System.out.println("El màxim és " + valorNou);
    }
}
