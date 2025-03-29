public class UsaGatRenat {
    public static void main(String[] args) {
        GatRenat renat = GatRenat.getInstancia();
        System.out.println("Inicialment Renat està " + renat.getPosicio());
        for (String posicio : args) {
            canviaPosicio(posicio);
            System.out.println("Ara està " + renat.getPosicio());
        }
    }

    private static void canviaPosicio(String novaPosicio) {
        
        if (novaPosicio.equals("1")) {
            GatRenat.getInstancia("estirat");
        } else if (novaPosicio.equals("2")) {
            GatRenat.getInstancia("assegut");
        } else if (novaPosicio.equals("3")) {
            GatRenat.getInstancia("dret");
        } else {
            GatRenat.getInstancia(novaPosicio);
        }
    }
}