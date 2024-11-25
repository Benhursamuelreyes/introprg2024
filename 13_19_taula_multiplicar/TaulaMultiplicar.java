/*
 * En aquesta ocasió desenvoluparem un programa que permeti construir taules de multiplicar 
 * personalitzades.
 */

public class TaulaMultiplicar {
    public static void main(String[] args) {
        int inicialPrimer = Integer.parseInt(args[0]);
        int finalPrimer = Integer.parseInt(args[1]);
        int inicialSegon = Integer.parseInt(args[2]);
        int finalSegon = Integer.parseInt(args[3]);
        int num;
        if (finalPrimer < inicialPrimer) {
            num = inicialPrimer;
        }
        for (int i = inicialPrimer; i <= finalPrimer; i++) {
            for (int j = inicialSegon; j <= finalSegon; j++) {
                int resultat;
                resultat = i * j;
                System.out.println(i + " x " + j + " = " + resultat);
            }
        }
    }
}