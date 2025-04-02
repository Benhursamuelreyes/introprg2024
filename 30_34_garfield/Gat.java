public class Gat {
    private String nom;
    private int vides;
    private String posicio = "estirat";

    public Gat(String nom) {
        this.nom = (nom == null || nom.isBlank()) ? "anònim" : nom;
        this.vides = 7;
        this.posicio = "estirat";
    }

    public Gat(String nom, int vides) {
        this(nom);
        setVides(vides);
    }

    public Gat(String nom, String posicio) {
        this(nom);
        setPosicio(posicio);
    }

    public Gat(String nom, int vides, String posicio) {
        this(nom);
        setVides(vides);
        setPosicio(posicio);
    }

    public String getNom() {
        return this.nom;
    }

    public int getVides() {
        return this.vides;
    }

    public void setVides(int vides) {
        if (vides >= 0) {
            this.vides = vides;
        }
    }

    public String getPosicio() {
        return this.posicio;
    }

    public void setPosicio(String posicio) {
        if (posicio != null && (posicio.equals("dret") || posicio.equals("assegut") || posicio.equals("estirat"))) {
            this.posicio = posicio;
        }
    }

    public boolean esViu() {
        return vides > 0;
    }

    public boolean esDret() {
        return posicio.equals("dret");
    }

    public boolean esAssegut() {
        return posicio.equals("assegut");
    }

    public boolean esEstirat() {
        return posicio.equals("estirat");
    }

    public String aixecat() {
        if (esDret()) {
            return "passo de fer res";
        }
        setPosicio("dret");
        return "ja m'aixeco";
    }

    public String seu() {
        if (esAssegut()) {
            return "passo de fer res";
        }
        setPosicio("assegut");
        return "ja m'assec";
    }

    public String estirat() {
        if (esEstirat()) {
            return "passo de fer res";
        }
        setPosicio("estirat");
        return "ja m'estiro";
    }
}
