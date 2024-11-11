/*
 * En aquest exercici desenvoluparàs el programa 
 * SumaInterval que demanarà dos valors enters i sumarà 
 * tots els nombres que hi hagin entre els dos, 
 * incloent-los. El programa mostrarà els càlculs 
 * intermitjos.
 */

public class SumaInterval {
    public static void main(String[] args) {
        int primer = 0;
        int segon = 0;
        
        System.out.println("primer?");
        primer = Integer.parseInt(Entrada.readLine());
        System.out.println("segon?");
        segon = Integer.parseInt(Entrada.readLine());

        if (primer > segon) {
            int temp = primer;
            primer = segon;
            segon = temp;
        }

        int suma = 0;
        for (int x = primer; x <= segon; x++) {
            System.out.println(suma + " + " + x + " = " + (suma + x));
            suma += x;
        }
    }
}
