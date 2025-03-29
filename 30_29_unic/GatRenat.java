public class GatRenat {
    private static GatRenat instancia;
    private String posicio;
    
    // Únic constructor privat
    private GatRenat() {
        this.posicio = "estirat";
    }
    
    // Mètodes estàtics per obtenir la instància
    public static GatRenat getInstancia() {
        if (instancia == null) {
            instancia = new GatRenat();
        }
        return instancia;
    }
    
    public static GatRenat getInstancia(int posicio) {
        GatRenat renat = getInstancia();
        switch (posicio) {
            case 1: renat.posicio = "estirat"; break;
            case 2: renat.posicio = "assegut"; break;
            case 3: renat.posicio = "dret"; break;
        }
        return renat;
    }
    
    public static GatRenat getInstancia(String posicio) {
        GatRenat renat = getInstancia();
        if (posicio.equals("estirat") || posicio.equals("assegut") || posicio.equals("dret")) {
            renat.posicio = posicio;
        }
        return renat;
    }
    
    public static GatRenat getInstancia(int posicio, String posicioStr) {
        GatRenat renat = getInstancia();
        switch (posicio) {
            case 1: renat.posicio = "estirat"; break;
            case 2: renat.posicio = "assegut"; break;
            case 3: renat.posicio = "dret"; break;
            default:
                if (posicioStr.equals("estirat") || posicioStr.equals("assegut") || posicioStr.equals("dret")) {
                    renat.posicio = posicioStr;
                }
        }
        return renat;
    }
    
    public String getPosicio() {
        return posicio;
    }
}