/*
 * Desenvolupa un programa anomenat Quadrat que esperi un valor enter positiu en args[0] i 
 * mostri un quadrat de " X" amb el costat indicat pel valor rebut.
 */

public class Quadrat {
    public static void  dibuixaQuadrat(int num) {
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= num; j++) {
                System.out.print(" X");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int num = Integer.parseInt(args[0]);
        dibuixaQuadrat(num);
    }
}