/*
 * En aquesta ocasió, el programa tindrà les següents modificacions
 */

public class EntersEntreComes {
    public static int llegirEnter() {
        String entrada = Entrada.readLine();
        while (!UtilString.esEnter(entrada)) {
            System.out.println("Per favor, un valor enter");
            entrada = Entrada.readLine();
        }
        int num = Integer.parseInt(entrada);
        return num;
    }

    public static void main(String[] args) {
        System.out.println("Quants?");
        int quants = llegirEnter();
        if (quants >= 1) {
            System.out.println("Separador?");
            String str = Entrada.readLine();
            if (str.isBlank()) {
                int[] valors = new int[quants];
                for (int i = 0; i < quants; i++) {
                    System.out.println("Valor " + (i + 1) + "?");
                    valors[i] = llegirEnter();
                }
                System.out.print(valors[0]);
                for (int i = 1; i < valors.length; i++) {
                    System.out.print(", " + valors[i]);
                }
                System.out.println();
            } else {
                char separador = str.charAt(0);
                int[] valors = new int[quants];
                for (int i = 0; i < quants; i++) {
                    System.out.println("Valor " + (i + 1) + "?");
                    valors[i] = llegirEnter();
                }

                String resultat = UtilString.entreComes(valors, separador);
                System.out.println(resultat);
            }
        } else {
            System.out.println("Res a fer");
        }
    }
}