/*
 * Desenvolupa un programa que demani un nombre enter positiu i dibuixi tants rombos com se li 
 * indiqui:
 */

public class Rombos {
    public static void main(String[] args) {
        System.out.println("quants?");
        int cantidad = Integer.parseInt(Entrada.readLine());

        if (cantidad >= 1) {
            for (int nCantidad = 0; nCantidad < cantidad; nCantidad++) {
                // Part superior del rombe
                for (int fila = 9; fila >= 0; fila--) {
                    // Punts
                    for (int punt = 0; punt < fila; punt++) {
                        System.out.print(".");
                    }
                    // Nombres creixents
                    for (int numero = fila; numero <= 9; numero++) {
                        System.out.print(numero);
                    }
                    // Nombres decreixents
                    for (int numero = 8; numero >= fila; numero--) {
                        System.out.print(numero);
                    }
                    // Punts
                    for (int punt = 0; punt < fila; punt++) {
                        System.out.print(".");
                    }
                    System.out.println();
                }

                // Part inferior del rombe
                for (int fila = 1; fila <= 9; fila++) {
                    // Punts
                    for (int punt = 0; punt < fila; punt++) {
                        System.out.print(".");
                    }
                    // Nombres creixents
                    for (int numero = fila; numero <= 9; numero++) {
                        System.out.print(numero);
                    }
                    // Nombres decreixents
                    for (int numero = 8; numero >= fila; numero--) {
                        System.out.print(numero);
                    }
                    // Punts
                    for (int punt = 0; punt < fila; punt++) {
                        System.out.print(".");
                    }
                    System.out.println();
                }
            }
        }
    }
}