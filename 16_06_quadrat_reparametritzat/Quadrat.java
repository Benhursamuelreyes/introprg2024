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
    public static void dibuixaLinia(int num, char c) {
        for (int k = 1; k <= num; k++) {
            System.out.print(" " + c);
        }
    }
    public static void dibuixaQuadrat(int num, char c) {
        for (int i = 1; i <= num; i++) {
            dibuixaLinia(num, c);
            System.out.println();
        }
    }
}
