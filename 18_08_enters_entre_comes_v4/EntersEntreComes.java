/*
 * En aquesta ocasió, el programa tindrà les següents modificacions
 */

public class EntersEntreComes {
    public static void main(String[] args) {
        System.out.print("Quants? ");
        String entrada = Entrada.readLine();
        while (UtilString.esEnter(entrada)) {
            if (UtilString.esEnter(entrada)) {
                int quants = Integer.parseInt(entrada);
                System.out.print("Separador? ");
                char separador = Entrada.readLine().charAt(0);

                int[] valors = new int[quants];
                for (int i = 0; i < quants; i++) {
                    System.out.print("Valor " + (i + 1) + "? ");
                    valors[i] = Integer.parseInt(Entrada.readLine());
                }
                String resultat = UtilString.entreComes(valors, separador);
                System.out.println(resultat);
            } else {
                System.out.println("Per favor, un valor enter");
            }
        }
        
    }
}