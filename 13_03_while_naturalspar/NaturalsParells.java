/*
 * Crea una nova versió d'aquest exercici. Aquest cop, el 
 * programa es dirà NaturalsParells, i també mostrarà els 
 * números de manera creixent. Ara, però, no els mostrarà 
 * tots sinó només els parells.
 */

public class NaturalsParells {
    public static void main(String[] args) {
        int valor = Integer.parseInt(args[0]);
        int numero = 2;
        if (valor <= 0) {
            System.out.println("Cap valor parell creixent entre 1 i " + valor);
        }
        while (numero <= valor) {
            System.out.println(numero);
            numero = numero + 2;
        }
    }
}
