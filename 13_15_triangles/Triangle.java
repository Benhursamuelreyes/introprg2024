/*
 * Desenvolupa un programa anomenat Triangle, que demani un nombre enter 
 * positiu i dibuixi tants triangles com se li indiqui.
 */

public class Triangle {
    public static void main(String[] args) {
        System.out.println("quants?");
        int cantidad = Integer.parseInt(Entrada.readLine());

        if (cantidad >= 1) {
            for (int nCantidad = 0; nCantidad < cantidad; nCantidad++) {
                //filas
                for (int fila = 9; fila >= 0; fila--) {
                    //System.out.print("fila " + fila + " ");
                    //punts
                    for (int punt = 0; punt < fila; punt++) {
                        System.out.print(".");
                    }
                    //numeros creixent
                    for (int numero = fila; numero <= 9; numero++) {
                        System.out.print(numero);
                    }
                    //numeros decreixent
                    for (int numero = 8; numero >= fila; numero--) {
                        System.out.print(numero);
                    }
                    //punts
                    for (int punt = 0; punt < fila; punt++) {
                        System.out.print(".");
                    }
                    System.out.println();
                }
            }
        }
    }
}