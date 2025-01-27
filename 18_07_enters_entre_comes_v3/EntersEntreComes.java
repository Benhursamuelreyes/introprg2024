/*
 * Desenvolupa un programa que mostri tres enters separats per comes tenint en comptes que els
 * En aquesta ocasió, el programa tindrà les següents modificacions:
 * 
 * Inicialment demanarà als usuaris quants valors vol introduir.
 * 
 * A continuació, llegirà els valors indicats.
 * 
 * Finalment, mostrarà els valors llegits separats per comes.
*/
public class EntersEntreComes {
    public static void main(String[] args) {
        System.out.println("Quants?");
        int numVoltas = Integer.parseInt(Entrada.readLine());
        if (numVoltas >= 0) {
            int[] numeros = new int[numVoltas];
            for (int i = 0; i < numVoltas; i++) {
                System.out.println("Valor " + (i + 1) + "?");
                numeros[i] = Integer.parseInt(Entrada.readLine());
            }
            System.out.print(numeros[0]);
            for (int i = 1; i < numeros.length; i++) {
                System.out.print(", " + numeros[i]);
            }
            System.out.println();
        } else {
            System.out.println("Res a fer");
        }
    }
}