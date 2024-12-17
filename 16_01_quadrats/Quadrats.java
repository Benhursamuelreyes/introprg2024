public class Quadrats {
    public static void main(String[] args) {
        System.out.println("quants?");
        int cantidad = Integer.parseInt(Entrada.readLine());

        if (cantidad >= 1) {
            for (int i = 0; i < cantidad; i++) {
                for (int j = 1; j <= 5; j++) {
                    for (int k = 1; k <= 5; k++) {
                        System.out.print("x ");
                    }
                    System.out.println();
                }
                System.out.println();
            }
        }
    }
}