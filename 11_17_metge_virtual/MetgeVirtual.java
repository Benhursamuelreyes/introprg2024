public class MetgeVirtual {
    public static void main(String[] args) {
        System.out.println("esternuts? (sí o no)");
        String esternuts = Entrada.readLine();
        
        if (esternuts.equals("sí")) {
            System.out.println("mal de cap? (sí o no)");
            String malCap = Entrada.readLine();

            if (malCap.equals("sí")) {
                System.out.println("problemes d'estómac? (sí o no)");
                String problemesEstómac = Entrada.readLine();

                if (problemesEstómac.equals("sí")) {
                    System.out.println("pren paracetamol");
                } else {
                    System.out.println("pren una aspirina");
                }
            } else {
                System.out.println("tos? (sí o no)");
                String tos = Entrada.readLine();

                if (tos.equals("sí")) {
                    System.out.println("edat?");
                    int edat = Integer.parseInt(Entrada.readLine());

                    if (edat < 12) {
                        System.out.println("Pren un caramel de mel.");
                    } else {
                        System.out.println("Pren un caramel d'eucaliptus.");
                    }
                } else {
                    System.out.println("Vine a la consulta.");
                }
            }
        } else {
            System.out.println("tos? (sí o no)");
            String tos = Entrada.readLine();

            if (tos.equals("sí")) {
                System.out.println("edat?");
                int edat = Integer.parseInt(Entrada.readLine());

                if (edat < 12) {
                    System.out.println("Pren un caramel de mel.");
                } else {
                    System.out.println("Pren un caramel d'eucaliptus.");
                }
            } else {
                System.out.println("Vine a la consulta.");
            }
        }
    }
}
