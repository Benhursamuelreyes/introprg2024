public class EndevinaControlat {
    public static void main(String[] args) {
        int nombrePensat = Integer.parseInt(args[0]);
        boolean partidaActiva = true;

        System.out.println("Endevina el nombre (entre 1 i 100)");
        while (partidaActiva) {
            System.out.println("Nombre?");
            String entrada = Entrada.readLine();
            if (entrada.isEmpty()) {
                System.out.println("Cancel·lat!");
                break;
            }
            if (!entrada.matches("[+-]?\\d+")) {
                System.out.println("Només nombres");
                continue;
            }
            boolean esValid = true;
            for (int i = 0; i < entrada.length(); i++) {
                char c = entrada.charAt(i);
                if (i == 0 && (c == '+' || c == '-')) {
                    continue; // Permetre signes al començament
                }
                if (!Character.isDigit(c)) {
                    esValid = false;
                    break;
                }
            }
            if (!esValid) {
                System.out.println("Només nombres");
                continue;
            }
            int nombre = Integer.parseInt(entrada);
            if (nombre < 1 || nombre > 100) {
                System.out.println("Fora de rang");
                continue;
            }
            if (nombre < nombrePensat) {
                System.out.println("Massa petit");
            } else if (nombre > nombrePensat) {
                System.out.println("Massa gran");
            } else {
                System.out.println("Correcte! El nombre era " + nombrePensat);
                partidaActiva = false;
            }
        }
    }
}
