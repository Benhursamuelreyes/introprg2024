/*
 * programa que solicita como mucho tres numeros para,
 * hacer una suma, con cada uno, y despues te da el
 * resultado. 
 */

 public class SumaPositius {
    public static void main(String[] args) {
        // creem la variable on guardarem el resultat de sumar
        int suma = 0;   // inicialment no hem sumat res i per tant és 0

        // demanem valors

        // declarem la variable que contindrà els valors llegits
        int valor = 0;

        // processem el primer valor
        if (valor >= 0) {
            System.out.println("Introdueix el primer valor");
            valor = Integer.parseInt(Entrada.readLine());
            if (valor >= 0) {
                suma = suma + valor;
            }
        }

        // processem el segon valor
        if (valor >= 0) {
            System.out.println("Introdueix el segon valor");
            valor = Integer.parseInt(Entrada.readLine());
            if (valor >= 0) {
                suma = suma + valor;
            }
        }
        

        // processem el tercer valor
        if (valor >= 0) {
            System.out.println("Introdueix el tercer valor");
            valor = Integer.parseInt(Entrada.readLine());
            if (valor >= 0) {
                suma = suma + valor;
            }
        }
        

        // mostrem el resultat
        System.out.println("La suma és " + suma);
    }
}
