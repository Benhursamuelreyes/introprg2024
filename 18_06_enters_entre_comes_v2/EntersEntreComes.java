/*
 * Desenvolupa un programa que mostri tres enters separats per comes tenint en comptes que els
 * tres valors es troben emmagatzemats en un array d'enters.
 * En aquesta ocasió, el programa tindrà les següents modificacions:
 * Els valors de l'array en comptes de ser assignats des del programa, els especificaran els
 * usuaris del programa.
 * De moment suposarem que els valors d'entrada són sempre enters vàlids.
 * En comptes de 3 valors a l'array, n'hi haurà 5
*/
public class EntersEntreComes {
    public static void main(String[] args) {
        int[] numeros = new int[5];

        System.out.println("Valor 1?");
        numeros[0] = Integer.parseInt(Entrada.readLine());
        System.out.println("Valor 2?");
        numeros[1] = Integer.parseInt(Entrada.readLine());
        System.out.println("Valor 3?");
        numeros[2] = Integer.parseInt(Entrada.readLine());
        System.out.println("Valor 4?");
        numeros[3] = Integer.parseInt(Entrada.readLine());
        System.out.println("Valor 5?");
        numeros[4] = Integer.parseInt(Entrada.readLine());

        System.out.println(numeros[0]);
        for (int i = 1; i < numeros.length; i++) {
            System.out.print(", " + numeros[i]);
        }
        System.out.println();
    }
}