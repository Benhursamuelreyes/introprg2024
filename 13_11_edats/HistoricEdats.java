/*
 * Desenvolupa el programa HistoricEdats que demani el nom d'una persona, la 
 * seva edat i l'any actual, i escrigui l'edat que tenia aquella persona 
 * cada any des del seu naixement.
 */

public class HistoricEdats {
    public static void main(String[] args) {
        String nom;
        int edat;
        int any;

        System.out.println("nom?");
        nom = Entrada.readLine();
        System.out.println("edat?");
        edat = Integer.parseInt(Entrada.readLine());
        System.out.println("any actual?");
        any = Integer.parseInt(Entrada.readLine());
        if (nom.isBlank() || edat < 0 || any < 2000 || any > 2024) {
           System.out.println("Entrada incorrecta");
        } else if (edat == 0) {
            System.out.println("Entrada incorrecta");
        } else {
            if (edat > 0) {
                //calcular any que vaig neixer
                int anyNeixer = any - edat;
                //treure missatge any que vaig neixer
                System.out.println("El " + anyNeixer + " vau néixer");
                anyNeixer++;
                //bucle per treure edats
                for (int i = 1; i < edat; i++) {
                    if (i != 1) {
                        System.out.println("El " + anyNeixer + " teníeu " + i + " anys");
                    } else {
                        System.out.println("El " + anyNeixer + " teníeu " + i + " any");
                    }
                    anyNeixer++;
                }
            }
            System.out.println("Adéu " + nom);
        }
    }
}