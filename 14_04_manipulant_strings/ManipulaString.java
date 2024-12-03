/*
 * Programa que demostra diferents manipulacions amb Strings
 */
public class ManipulaString {
    public static void main(String[] args){
        System.out.println("Paraula?");
        String paraula = Entrada.readLine();

        // Mostra la longitud de la paraula (quantes lletres conté)
        System.out.println("La longitud és " + paraula.length());

        // Mostra la segona lletra de la paraula
        if (paraula.length() >= 2) {
            System.out.println("La segona lletra és '" + paraula.charAt(1) + "'");
        } else {
            System.out.println("La paraula és massa curta per tenir una segona lletra.");
        }        

        // Mostra la darrera lletra de la paraula
        System.out.println("La darrera lletra és '" + paraula.charAt(paraula.length() - 1) + "'");

        // Mostra la penúltima lletra de la paraula
        if (paraula.length() >= 2) {
            System.out.println("La penúltima lletra és '" + paraula.charAt(paraula.length() - 2) + "'");
        } else {
            System.out.println("La paraula és massa curta per tenir una segona lletra.");
        }

        // Mostra la paraula amb totes les lletres en majúscules
        System.out.println("La paraula en majúscules és \"" + paraula.toUpperCase() + "\"");

        // Una composició formada per la primera lletra de la paraula en
        // majúscules, seguida de les següents tres lletres en minúscules. Per
        // exemple, si la paraula és «nEkAnE», resultatà en «Neka».
        if (paraula.length() >= 4) {
            String composicio = "";
            for (int i = 0; i < 4; i++) {
                if (i == 0) {
                    composicio += Character.toUpperCase(paraula.charAt(i));
                } else {
                    composicio += Character.toLowerCase(paraula.charAt(i));
                }
            }
            System.out.println("La composició de quatre primeres és \"" + composicio + "\"");
        } else {
            System.out.println("La paraula és massa curta per aquesta composició.");
        }

        // Mostra una composició formada per la darrera lletra de la paraula,
        // seguida de les tres primeres. (ex. si la paraula és «Nekane»
        // mostrarà «eNek»)
        if (paraula.length() >= 4) {
            String composicio = "";
            composicio += Character.toLowerCase(paraula.charAt(paraula.length()-1));
            for (int i = 0; i < 3; i++) {
                if(i == 0){
                    composicio += Character.toUpperCase(paraula.charAt(i));
                }else{
                    composicio += Character.toLowerCase(paraula.charAt(i));
                }
            }
            System.out.println("La composició de quatre és \"" + composicio + "\"");
        } else {
            System.out.println("La paraula és massa curta per aquesta composició.");
        }

        // Com en el cas anterior però ara corregint les majúscules i
        // minúscules de manera que la primera sigui majúscules i la resta en
        // minúscules.  (ex. si la paraula és «Nekane» mostrarà «Enek»)
        if (paraula.length() >= 4) {
            String composicio = "";
            for (int i = 0; i < 4; i++) {
                if (i == 0) {
                    // Primera lletra: agafem la última de la paraula i la posem en majúscula
                    composicio += Character.toUpperCase(paraula.charAt(paraula.length() - 1));
                } else {
                    // Les següents tres lletres: agafem les primeres i les posem en minúscula
                    composicio += Character.toLowerCase(paraula.charAt(i - 1));
                }
            }
            System.out.println("La composició de quatre corregint majúscules és \"" + composicio + "\"");
        } else {
            System.out.println("La paraula és massa curta per aquesta composició.");
        }        
    }
}