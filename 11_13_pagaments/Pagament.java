/*
 * programa que simula hacer las cosa de una caja 
 * registradora. 
 */

public class Pagament {
    public static void main(String[] args) {
        int preu;
        int paga;

        System.out.println("Preu?");
        preu = Integer.parseInt(Entrada.readLine());
        System.out.println("Paga?");
        paga = Integer.parseInt(Entrada.readLine());

        if (preu < paga) {
            int resultat = paga - preu;
        System.out.println("Sobren " + resultat + "€");
        } else if (preu > paga) {
            int resultat = preu - paga;
            System.out.println("Falten " + resultat + "€");
        } else {
            System.out.println("No sobra ni falta res");
        }
    }
}
