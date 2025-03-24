/*
 * Posem en pràctica la possibilitat d'afegir més d'un constructor al nostre amic Renat. En 
 * concret, ens interessarà permetre crear instàncies de les següents maneres:
 */

public class GatRenat {
    private int vides;
    private String posicio;
    public GatRenat() {
        this(7, "estirat"); 
    }
    public GatRenat(int vides) {
        this(vides, "estirat");
    }
    public GatRenat(String posicio) {
        this(7, posicio);
    }
    public GatRenat(int vides, String posicio) {
        this.setVides(vides);
        this.setPosicio(posicio);
    }
    public void setVides(int vides) {
        if (vides >= 0) {
            this.vides = vides;
        } else {
            this.vides = 7;
        }
    }
    public void setPosicio(String posicio) {
        if (posicio == null || !(posicio.equals("estirat") || posicio.equals("assegut") || posicio.equals("dret"))) {
            this.posicio = "estirat";
        } else {
            this.posicio = posicio;
        }
    }
    public int getVides() {
        return vides;
    }
    public String getPosicio() {
        return posicio;
    }

    @Override
    public String toString() {
        return String.format("Vides: %d. Posició: %s", vides, posicio);
    }
    public static void main(String[] args) {
        GatRenat[] renats = {
            new GatRenat(),         // tot per defecte
            new GatRenat(8),        // 8 vides i posició per defecte
            new GatRenat("dret"),   // posició dret i vides per defecte
            new GatRenat(8, "dret") // 8 vides i posició dret
    
        };
        for (GatRenat renat: renats) {
            System.out.println(renat);
        }
    }
}
