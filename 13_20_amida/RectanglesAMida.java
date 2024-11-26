public class RectanglesAMida {
    public static void main(String[] args) {
        String num = "1";
        int numRectangles = 0;
        int totalPunts = 0;

        while (!num.isBlank() || num.matches("-?\\d+")) {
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
        if (numRectangles > 0) {
            System.out.println("Rectangles: " + numRectangles);
            System.out.println("Punts: " + totalPunts);
        } else {
            System.out.println("Cap rectangle dibuixat");
        }
    }
}