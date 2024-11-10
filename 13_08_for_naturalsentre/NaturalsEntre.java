/*
 * Crea una nova versió d'aquest exercici; aquest cop amb 
 * el bucle for.
 */

public class NaturalsEntre {
    public static void main(String[] args) {
        int numeroAlfa;
        int numeroOmaga;
        

        System.out.println("Valor inicial?");
        numeroAlfa = Integer.parseInt(Entrada.readLine());
        if (numeroAlfa < 0) {
            System.out.println("Valor no vàlid");
            return;
        }

        System.out.println("Valor final?");
        numeroOmaga = Integer.parseInt(Entrada.readLine());
        
        if (numeroOmaga < 0 || numeroAlfa > numeroOmaga) {
            System.out.println("Valor no vàlid");
            return;
        }
        System.out.println("Salt?"); 
        int salt = Integer.parseInt(Entrada.readLine()); 
        if (salt <= 0) { 
            System.out.println("Valor no vàlid");
            return;
        }
        for (int numero = numeroAlfa; numero <= numeroOmaga; numero += salt) {
            System.out.println(numero);
        }
    }
}
