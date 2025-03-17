/*
 * Afegeix al repertori de mètodes de Ascensor els següents:
 * esAbaix() i esAdalt() retornen cert quan l'ascensor es troba al primer i al darrer pis
 * respectivament.
 * esEnMoviment() retorna cert quan està pujant o baixant.
 * comEsta() retorna un String amb el moviment i el pis. Per exemple, si està pujant en el
 * pis 1, el missatge serà pujant al pis 1.
 */

public class UsaAscensor {
    private static boolean esEnter(String entrada) {
        if (entrada == null || entrada.isEmpty()) {
            return false;
        }
        for (int i = 0; i < entrada.length(); i++) {
            char c = entrada.charAt(i);
            if (i == 0 && (c == '-' || c == '+')) {
                continue; 
            }
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Ascensor ascensor = new Ascensor();
        System.out.println("Pis inicial: " + ascensor.getPis());
        System.out.println("Moviment inicial: " + ascensor.getMoviment());
        System.out.println("Introdueix nou pis:");
        String entradaPis = Entrada.readLine().trim();
        if (esEnter(entradaPis)) {
            ascensor.setPis(Integer.parseInt(entradaPis));
        }

        System.out.println("Introdueix nou moviment:");
        ascensor.setMoviment(Entrada.readLine());

        System.out.println("Pis final: " + ascensor.getPis());
        System.out.println("Moviment final: " + ascensor.getMoviment());
        System.out.println("Estat de l'ascensor: " + ascensor.comEsta());
    }
}