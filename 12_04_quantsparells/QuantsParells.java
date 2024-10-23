public class QuantsParells {
    public static void main(String[] args) {
        int num = 0;
        int contador = 0;

        System.out.println("Introdueix un valor");
        num = Integer.parseInt(Entrada.readLine());

        while (num >= 0) {
            if (num % 2 == 0) {
                num = contador;
                contador++;
            }
            System.out.println("Introdueix un valor");
            num = Integer.parseInt(Entrada.readLine());
        }
        System.out.println("Nombre de parells introduïts: " + contador);
    }
}