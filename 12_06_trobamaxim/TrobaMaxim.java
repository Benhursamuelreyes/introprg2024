/*
 * Desarrolla un programa llamado TrobaMaxim, que vaya
 * pidiendo enteros positivos y que, en el momento que 
 * reciba uno negativo, muestre el valor máximo positivo 
 * introducido y finalice la ejecución.
 */

public class TrobaMaxim {
    public static void main(String[] args) {
        int valor = 0;
        int maxim = 0;

        System.out.println("Introdueix un valor");
        valor = Integer.parseInt(Entrada.readLine());

        while (valor >= 0) {
            if (valor > maxim) {
                maxim = valor;
            } 

            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine());
        }
        System.out.println("El màxim és " + maxim);
    }
}
