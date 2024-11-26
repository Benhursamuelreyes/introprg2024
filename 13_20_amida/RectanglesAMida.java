/*
 * En aquesta ocasió desenvoluparàs un programa anomenat RectanglesAMida que anirà demanant 
 * nombres enters fins rebre'n un de negatiu o bé una cadena buida o només formada per espais 
 * en blanc.
 */

public class RectanglesAMida {
    public static void main(String[] args) {
        String num = "1";
        int numRectangles = 0;
        int totalPunts = 0;

        if (num.isBlank()) {
            System.out.println("Cap rectangle dibuixat");
        } else {
            while (!num.isBlank()) {
                int numFilaAnt = Integer.parseInt(num);
                System.out.println(numFilaAnt + " x ?");
                int numFilaPost = Integer.parseInt(Entrada.readLine());
                if (numFilaPost != 0) {
                    for (int i = 0; i < numFilaPost; i++) {
                        System.out.print(i % 10);
                    }
    
                    System.out.println();
                    for (int fila = 0; fila < numFilaAnt; fila++) {
                        if (fila > 0) {
                            System.out.print(fila % 10 + " ");
                        }
                        for (int col = 0; col < numFilaPost; col++) {
                            if (col > 0) {
                                System.out.print("*");
                            }
                        }
                        System.out.println();
                    }
                    totalPunts += numFilaAnt * numFilaPost;
                    numRectangles++;
                    numFilaAnt = numFilaPost;
                }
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