public class Gat implements EsserViu {
    private int vides;
    private final String nom;

    public Gat(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            this.nom = "anònim";
        } else {
            this.nom = nom.trim();
        }
        this.vides = 7;
    }

    public Gat(String nom, int vides) {
        this(nom);
        this.vides = vides;
    }

    public String getNom() {
        return nom;
    }

    public int getVides() {
        return vides;
    }
    
    public void setVides(int vides) {
        this.vides = vides;
    }

    @Override
    public boolean esViu() {
        return vides > 0;
    }

    @Override
    public String mor() {
        if (esViu()) {
            vides--;
            return "adéu món cruel";
        } else {
            return "ja l'he espifiada";
        }
    }

    @Override
    public String reviu() {
        if (esViu()) {
            return "encara miolo";
        } else {
            if (vides == 0) {
                vides = 1;
            }
            return "guai!";
        }
    }
}
