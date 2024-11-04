/*
 * Desenvolupa un programa anomenat Estadistiques, que
 * vagi demanant enters positius i que, en el moment que
 * rebi un de negatiu. Un cop finalitzada la càrrega de
 * dades, el programa mostrarà els següents estadístics
 * respecte el que ha rebut:
 */

public class Estadistiques {
    public static void main(String[] args) {
        int valor = 0;
        int valorMax = 0;
        int valorMin;
        int suma = 0;
        int nValor = 0;

        System.out.println("Introdueix un valor");
        valor = Integer.parseInt(Entrada.readLine());
        valorMin = valor;

        while (valor >= 0) {
            suma += valor;
            nValor++;

            if (valor > valorMax) {
                valorMax = valor;
            }
            if (valor < valorMin) {
                valorMin = valor;
            }

            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine());
        }
        if (nValor > 0) {
            double mitjana = (double) suma / nValor;
            System.out.println("El mínim és: " + valorMin);
            System.out.println("La mitjana és: " + mitjana);
            System.out.println("El màxim és: " + valorMax);

        } else {
            System.out.println("Cap valor vàlid introduït");
        }
    }
}