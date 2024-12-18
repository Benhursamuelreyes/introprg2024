/*
 * Desenvolupa el programa LloroQuadrat que implementi una versió del lloro que, com és 
 * tradicional, vagi demanant texts i els repeteixi fins que arribi un text en blanc o buit.
 */

public class LloroQuadrat {
    public static void main(String[] args) {
        System.out.println(" El lloro espera paraula:");
        String paraula = Entrada.readLine();
        while (!paraula.isBlank()) {
            if (paraula.equals(" dibuixa quadrat")) {
                dibuixaQuadrat();
            } else if (paraula.equals("dibuixa rectangle")) {
                dibuixaRectangle();
            } else {
                System.out.println(" El lloro repeteix: " + paraula);
            }
            System.out.println(" El lloro espera paraula:");
            paraula = Entrada.readLine();
        }
        System.out.println("Adéu");
    }

    public static void dibuixaQuadrat() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(" X");
            }
            System.out.println();
        }
    }
    public static void dibuixaRectangle() {
        for (int linia=1; linia <= 5; linia++) {
            for (int columna=1; columna <= 10; columna++) {
                System.out.print(" X");
            }
            System.out.println();
        }
    }
}
