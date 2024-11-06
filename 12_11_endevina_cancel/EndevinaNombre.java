/*
 * Tornem a l'exercici que implementava el joc d'endevinar 
 * En aquesta ocasió desenvoluparem una nova versió que 
 * millorarà l'exercici. Mantindrem el nom del programa, 
 * però. La versió anterior obligava els usuaris a e
 * ncertar per poder finalitzar. Aquesta nova versió 
 * ofereix la possibilitat de sortir del joc en rebre una 
 * cadena buida (recordes isEmpty()?). Quan els usuaris 
 * entrin la cadena buida, el programa respondrà amb el 
 * missatge "Cancel·lat!" i finalitzarà.
 */

public class EndevinaNombre {
    public static void main(String[] args) {
        int nombrePensat = Integer.parseInt(args[0]);
        String entrada = "";
        int num = 0;

        System.out.println("Ves introduint enters entre 1 i 100 fins que encertis el que jo he pensat");
        System.out.println("Introdueix un valor");
        entrada = Entrada.readLine();
        if (!entrada.isEmpty()) {
            num = Integer.parseInt(entrada);
        }
        while (!entrada.isEmpty() && num != nombrePensat) {
            if (num < 1) {
                System.out.println("Com a mínim 1");
            } else if (num >100) {
                System.out.println("Com a màxim 100");
            } else if (num > nombrePensat) {
                System.out.println("És més petit que " + num);
            } else {
                System.out.println("És més gran que " + num);
            }
            System.out.println("Introdueix un valor");
            entrada = Entrada.readLine();
            if (!entrada.isEmpty()) {
                num = Integer.parseInt(entrada);
            }
        }
        if (entrada.isEmpty()) {
            System.out.println("Cancel·lat!");
        } else {
            System.out.println("Has encertat!");
        }
    }
}