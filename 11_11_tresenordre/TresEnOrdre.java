/*
 *  programa que ordena de menor a mayor tres numeros.
 */

public class TresEnOrdre {
    public static void main(String[] args) {
        System.out.println("Primer?");
        int primerNumero = Integer.parseInt(Entrada.readLine());
        System.out.println("Segon?");
        int segonNumero = Integer.parseInt(Entrada.readLine());
        System.out.println("Tercer?");
        int tercerNumero = Integer.parseInt(Entrada.readLine());

        if (primerNumero <= segonNumero && segonNumero <= tercerNumero) {
            System.out.println(primerNumero + ", " + segonNumero + " i " + tercerNumero);
        } else if (primerNumero <= tercerNumero && tercerNumero <= segonNumero) {
            System.out.println(primerNumero + ", " + tercerNumero + " i " + segonNumero);
        } else if (segonNumero <= primerNumero && primerNumero <= tercerNumero) {
            System.out.println(segonNumero + ", " + primerNumero + " i " + tercerNumero);
        } else if (segonNumero <= tercerNumero && tercerNumero <= primerNumero) {
            System.out.println(segonNumero + ", " + tercerNumero + " i " + primerNumero);
        } else if (tercerNumero <= primerNumero && primerNumero <= segonNumero) {
            System.out.println(tercerNumero + ", " + primerNumero + " i " + segonNumero);
        } else {
            System.out.println(tercerNumero + ", " + segonNumero + " i " + primerNumero);
        }
    }
}
