public class Quadrats {
    public static void dibuixaQuadrats() {
        System.out.println("Quants?");
        int cantidad = Integer.parseInt(Entrada.readLine());
        if (cantidad >= 1) {
            for (int i = 0; i < cantidad; i++) {
                dibuixaQuadrat();
                System.out.println();
            }
        }
    }
    public static void dibuixaQuadrat() {
        for (int j = 1; j <= 5; j++) {
            dibuixaLinia();
            System.out.println();
        }
    }
    public static void dibuixaLinia() {
        for (int k = 1; k <= 5; k++) {
            System.out.print(" X");
        }
    }
    
    public static void main(String[] args) {
        dibuixaQuadrats();
    }
}
