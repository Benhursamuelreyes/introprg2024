public class Semafor {
    public static void main(String[] args) {
        System.out.println("Ets major d'edat?");
        String entrada = Entrada.readLine();
        for (int i = 0; i < entrada.length(); i++) {
            char c = entrada.charAt(i);
            if (c == ' ') {
                continue;
            }
        }
        boolean esMajor = UtilitatsConfirmacio.respostaABoolean(entrada);
        
        if (esMajor == true) {
            System.out.println("Color?");
            String color = Entrada.readLine();
            if (color.equals("vermell")) {
                System.out.println("espera");
            } else if (color.equals("groc")) {
                System.out.println("corre!");
            } else if (color.equals("verd")) {
                System.out.println("passa");
            } else {
                System.out.println("ves a l'oculista");
            }
        } else {
            System.out.println("No pots fer servir aquest programa sense supervisió");
        }

        
    }
}
