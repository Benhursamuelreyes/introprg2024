/*
 * Desarrolla un programa llamado Lloro, que vaya pidiendo
 * palabras y las repita hasta que reciba una respuesta en
 * blanco o bien vacía. Es decir, la respuesta sea una
 * cadena vacía o bien sólo espacios.
 */

public class Lloro {
   public static void main(String[] args) {
        String palabra = "";

        System.out.println("El lloro espera paraula:");
        palabra = Entrada.readLine();

        while (!palabra.isEmpty()) {
            System.out.println("El lloro repeteix: " + palabra);

            System.out.println("El lloro espera paraula:");
            palabra = Entrada.readLine();
        }
        System.out.println("Adéu");
   } 
}
