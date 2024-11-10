/*
 * 
 */

public class NaturalsEntre {
    public static void main(String[] args) {
        int numeroAlfa;
        int numeroOmaga;
        int numero;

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
        numero = numeroAlfa;
        while (numero <= numeroOmaga) {
            System.out.println(numero);
            numero += salt;
        }
    }
}
