/*
 * Desenvolupa un programa anomenat SequenciaCreixent, que
 * vagi demanant nombres enters creixents i s'aturi en el
 * moment que s'introdueixi un que no és més gran que 
 * l'anterior. Finalment, el programa indicarà la longitud 
 * de la seqüència introduïda, és a dir, quants valors 
 * s'han introduït de manera creixent.
 */

public class SequenciaCreixent {
    public static void main(String[] args) {
        int numCreixent = 0;
        int numAnterior = 0;
        int numActual = 0;

        System.out.println("Introdueix un valor:"); numActual = Integer.parseInt(Entrada.readLine()); numAnterior = numActual;

        do {
            System.out.println("Introdueix un valor:");
            numActual = Integer.parseInt(Entrada.readLine());

            if (numActual > numAnterior) {
                numCreixent++;
                numAnterior = numActual;
            }
        } while (numActual > numAnterior);

        System.out.println("Longitud de la següència creixent: " + numCreixent);
    }
}
