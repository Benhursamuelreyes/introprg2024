/*
 * Programa que indica si el número proporcionat com a primer argument
 * és parell o senar.
 * Si no s'especifica cap número, el resultat és indeterminat.
 */
public class ParellSenar {
    public static void main(String[] args) {
        if (args.length > 0) {
            int numero = Integer.parseInt(args[0]);
            String resultat = (numero % 2 == 0) ? "parell" : "senar";
            System.out.println("El número " + numero + " és " + resultat);
        }
    }
}