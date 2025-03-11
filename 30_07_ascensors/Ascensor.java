/*
 * En aquesta ocasió disposarà d'una funció anomenada creaAscensorsEnEscala() que rebrà un 
 * nombre d'ascensors i retornarà un array amb el nombre d'ascensors especificat de manera 
 * que cada ascensor estarà en el pis indicat per la seva posició a l'array.
 */

public class Ascensor {
    int pis = -1;
    public String moviment;
    public static Ascensor[] creaAscensorsEnEscala(int quants) {
        Ascensor[] ascensors = new Ascensor[quants];
        for (int i = 0; i < quants; i++) {
            ascensors[i] = new Ascensor();
            ascensors[i].pis = i;
        }
        return ascensors;
    }
    public static boolean esEnter(String endrada) {
        if (endrada == null || endrada.isEmpty()) return false;
        for (int i = 0; i < endrada.length(); i++) {
            if (!Character.isDigit(endrada.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Cal indicar un únic valor enter.");
            return;
        }
        if (!esEnter(args[0])) {
            System.out.println("Cal indicar un únic valor enter.");
            return;
        }
        int quants = Integer.parseInt(args[0]);
        if (quants == 0) {
            System.out.println("Cal indicar un únic valor enter.");
            return;
        }
        Ascensor[] ascensors = creaAscensorsEnEscala(quants);
        for (int i = 0; i < ascensors.length; i++) {
            System.out.printf("Ascensor %d al pis %d%n", i, ascensors[i].pis);
        }
    }
}
