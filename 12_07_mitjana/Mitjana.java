/*
 * Recordes l'exercici de sumar notes? Doncs en aquesta ocasió en faràs un
 * que, en comptes de dir-te la suma de notes, t'informarà de la nota
 * mitjana corresponent a les notes introduïdes.
 */

public class Mitjana {
    public static void main(String[] args) {
        int nota = 0;
        int nNotes = 0;
        double sumaNotes = 0;

        System.out.println("Introdueix un valor");
        nota = Integer.parseInt(Entrada.readLine());

        while (nota >= 0 && nota <= 100) {
            //if (nota >= 0 && nota <= 100) {
            nNotes++;
            //}
            sumaNotes = sumaNotes + nota;

            System.out.println("Introdueix un valor");
            nota = Integer.parseInt(Entrada.readLine());
        }
        sumaNotes = sumaNotes / nNotes;

        if (nota >= 0 && nota <= 100) {
            System.out.println("La mitjana de les notes vàlides és " + sumaNotes);
        } else {
            System.out.println("Cap nota vàlida introduïda");
        }
    }
}