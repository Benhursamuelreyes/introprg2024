/*
 * Escriu un programa anomenat QuadratNombres, que demani un enter entre 1 i 
 * 9, i "dibuixi" un quadrat amb els nombres del 1 fins el valor de     
 * l'entrada.
 */

public class QuadratNombres {
    public static void main(String[] args) {
        System.out.println("Valor final?");
        int fin = Integer.parseInt(Entrada.readLine());
        if (fin < 1 || fin > 9) {
            System.out.println("Valor inadequat");
        } else {
            for (int i = 1; i <= fin; i++) {
                for (int j = 1; j <= fin; j++) {
                    System.out.print(" " + j);
                }
                System.out.println();
            }
        }
    }
}
