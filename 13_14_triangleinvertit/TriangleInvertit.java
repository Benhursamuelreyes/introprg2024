public class TriangleInvertit {
    public static void main(String[] args) {
        System.out.println("Nombre?");
        int nombre = Integer.parseInt(Entrada.readLine());
        if (nombre < 1 || nombre > 9) {
            System.out.println("Valor inadequat");
        } else {
            for (int i = 1; i <= nombre; i++) {
                //System.out.print("linia " + i + " ");
                for (int j = 1; j <= nombre - i; j++) {
                    System.out.print(j + ", ");
                    
                }
                System.out.println(nombre - i + 1);
            }
        }
    }
}
