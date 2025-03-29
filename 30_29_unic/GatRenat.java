public class GatRenat {
    private static GatRenat instancia;
    private String posicio;
    private int vides;
    
    // Únic constructor privat
    private GatRenat() {
        this.posicio = "estirat";
        this.vides = 7;  // Valor inicial de vides
    }
    
    // Mètodes estàtics per obtenir la instància
    public static GatRenat getInstancia() {
        if (instancia == null) {
            instancia = new GatRenat();
        }
        return instancia;
    }
    
    public static GatRenat getInstancia(int vides) {
        GatRenat renat = getInstancia();
        if (vides > 0) {  // Només canviem si el valor és positiu
            renat.vides = vides;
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
    
    public static GatRenat getInstancia(int vides, String posicio) {
        GatRenat renat = getInstancia();
        if (vides > 0) {
            renat.vides = vides;
        }
        if (posicio.equals("estirat") || posicio.equals("assegut") || posicio.equals("dret")) {
            renat.posicio = posicio;
        }
        return renat;
    }
    
    // Getter per a la posició
    public String getPosicio() {
        return posicio;
    }
    
    // Getter per a les vides
    public int getVides() {
        return vides;
    }
}