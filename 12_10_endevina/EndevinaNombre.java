/*
 * En aquesta ocasió desenvoluparem un programa anomenat 
 * EndevinaNombre, que es pensarà un nombre enter entre el 
 * 1 i el 100, i reptarà els usuaris a que l'endevini.
 */

public class EndevinaNombre {
    public static void main(String[] args) {
        int nombrePensat = Integer.parseInt(args[0]);
        int valor = 0;

        System.out.println("Introdueix un valor");
        valor = Integer.parseInt(Entrada.readLine());

        while (valor != nombrePensat) {
            if (valor < 1) {
                System.out.println("Com a mínim 1");
            } else if (valor >100) {
                System.out.println("Com a màxim 100");
            } else if (valor > nombrePensat) {
                System.out.println("És més petit que " + valor);
            } else {
                System.out.println("És més gran que " + valor);
            }
            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine());
        }
        System.out.println("Has encertat!");
    }
}
