/*
 * Desenvolupa un programa anomenat Naturals que rebi per 
 * línia de comandes un número i mostri tots els valors    
 * enters positius entre el 1 i aquest número.
 */

public class Naturals {
    public static void main(String[] args) {
        int valor = Integer.parseInt(args[0]);
        int numero = 1;
        if (valor <= 0) {
            System.out.println("Cap valor creixent entre 1 i " + valor);
        }
        while (numero <= valor) {
            System.out.println(numero);
            numero = numero + 1;
        }
    }
}
