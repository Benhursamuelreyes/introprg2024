/*
 * En aquesta ocasió desenvoluparàs un programa anomenat RectanglesAMida que anirà demanant 
 * nombres enters fins rebre'n un de negatiu o bé una cadena buida o només formada per espais 
 * en blanc.
 */

public class RectanglesAMida {
    public static void main(String[] args) {
        int numFila = 1;
        int numRectangles = 0;
        int totalPunts = 0;
        int numColumna = 0;
        
        System.out.println(numFila + " x ?");
        String entrada = Entrada.readLine();
        if (!entrada.isBlank()) {
            numColumna = Integer.parseInt(entrada);
        }
        
        while (!entrada.isBlank() && numColumna > 0) {            
            System.out.print("  ");
            for (int i = 0; i < numColumna; i++) {
                System.out.print(i % 10);
            }
                System.out.println();
            

            for (int fila = 0; fila < numFila; fila++) {
                System.out.print(fila % 10 + " ");
                for (int col = 0; col < numColumna; col++) {
                    System.out.print("*");
                }
                System.out.println();
            }

            totalPunts += numFila * numColumna;
            numRectangles++;
            numFila = numColumna;

            System.out.println(numFila + " x ?");
            entrada = Entrada.readLine();
            if (!entrada.isBlank()) {
                numColumna = Integer.parseInt(entrada);
            }
        }
        if (numRectangles > 0) {
            System.out.println("Rectangles: " + numRectangles);
            System.out.println("Punts: " + totalPunts);
        } else {
            System.out.println("Cap rectangle dibuixat");
        }
    }
}