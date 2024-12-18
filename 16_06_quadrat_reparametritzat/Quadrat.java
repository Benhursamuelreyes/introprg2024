/*
 * Farem ara una nova versió del quadrat parametritzat. En aquesta ocasió, el programa serà 
 * capaç de mostrar un caràcter diferent de X a partir del que main() rebi a args[1]
 */

public class Quadrat {
    public static void main(String[] args) {
        int num = Integer.parseInt(args[0]);
        char c = args[1].charAt(0);
        dibuixaQuadrat(num, c);
        
    }
    public static void dibuixaQuadrat(int num, char c) {
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= num; j++) {
                System.out.print(" " + c);
            }
            System.out.println();
        }
    }
}
