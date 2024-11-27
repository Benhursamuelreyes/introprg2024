public class RectanglesAMida {
    public static void main(String[] args) {
        int numFila = 1;
        int numRectangles = 0;
        int totalPunts = 0;
        
        System.out.println(numFila + " x ?");
        String entrada = Entrada.readLine();

        while (!entrada.isBlank()) {
            int numColumna = Integer.parseInt(entrada);
            

            if (numColumna > 0) {
                System.out.print("   ");
                for (int i = 0; i < numColumna; i++) {
                    System.out.print(i % 10);
                }
                System.out.println();
            }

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
        }
        if (numRectangles > 0) {
            System.out.println("Rectangles: " + numRectangles);
            System.out.println("Punts: " + totalPunts);
        } else {
            System.out.println("Cap rectangle dibuixat");
        }
    }
}