/*
 * En aquesta ocasió protegirem les propietats de l'ascensor de manera que:
 * 
 *  el pis sempre sigui un valor entre -1 i 10
 *  el moviment sempre sigui un dels següents valors: aturat, pujant, baixant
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
        if (args.length >= 1) {
            if (esEnter(args[0])) { // Verificar si el primer argumento es un número entero
                int nouPis = Integer.parseInt(args[0]);
                ascensor.setPis(nouPis);
            } else {
                System.out.println("Error: El primer argument ha de ser un número enter.");
            }
        }
        if (args.length >= 2) {
            ascensor.setMoviment(args[1]);
        }
        System.out.println("Pis final: " + ascensor.getPis());
        System.out.println("Moviment final: " + ascensor.getMoviment());
    }
}