/*
 * Torna a considerar la classe Hora.
 * 
 * La versió anterior estava fent servir un tipus d'excepció molt genèric. De fet el més
 * genèric: Exception!
 * 
 * En aquest exercici faràs servir una excepció més concreta: IllegalArgumentException.
 */

public class UsaHora {
    public static void main(String[] args) {
        System.out.println("Intentarem crear una hora amb valors no vàlids");
        try {
            Hora hora = new Hora(-1, 1, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Argument il·legal!");
        }
    }
}