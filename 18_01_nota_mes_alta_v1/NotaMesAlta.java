public class NotaMesAlta {
    public static void main(String[] args) {
        int maxim = 0;
        int contador = 0;
        System.out.println("Introdueix les notes (-1 per finalitzar)");
        int valor = Integer.parseInt(Entrada.readLine());
        while (valor >= 0 && valor <= 10) {
            if (valor > maxim) {
                maxim = valor;
            }
            contador++;
            valor = Integer.parseInt(Entrada.readLine());
        }
        if (contador >= 2) {
            System.out.println("La nota més alta és " + maxim);
        } else {
            System.out.println("Com a mínim calen dues notes");
        }
    }
}
