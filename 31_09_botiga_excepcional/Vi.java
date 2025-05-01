public class Vi {
    private final String ref;
    private final String nom;
    private int preu;
    private int estoc;

    // Constructores
    public Vi(String ref, String nom, int preu) {
        this(ref, nom, preu, 0);
    }

    public Vi(String ref, String nom, int preu, int estoc) {
        this.ref = ref;
        this.nom = normalitzaNom(nom);
        this.preu = (preu < 0) ? -1 : preu;
        this.estoc = (estoc < 0) ? -1 : estoc;
    }

    public String getRef() {
        return ref;
    }

    public String getNom() {
        return nom;
    }

    public int getPreu() {
        return preu;
    }

    public void setPreu(int nouPreu) {
        if (nouPreu >= 0) {
            this.preu = nouPreu;
        }
    }

    public int getEstoc() {
        return estoc;
    }

    public void setEstoc(int nouEstoc) {
        if (nouEstoc >= 0) {
            this.estoc = nouEstoc;
        }
    }

    public boolean esValid() {
        return !ref.isBlank() && !nom.equals("NOM NO VÀLID!") && preu >= 0 && estoc >= 0;
    }

    public static String normalitzaNom(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            return "NOM NO VÀLID!";
        }
        return nom.trim().replaceAll("\\s+", " ");
    }

    public String[] aArrayString() {
        return new String[]{this.ref, this.nom, String.valueOf(this.preu), String.valueOf(this.estoc)};
    }

    public static Vi deArrayString(String[] dades) {
        if (dades == null || dades.length != 4) {
            return null;
        }

        String ref = dades[0].trim();
        if (ref.isEmpty()) {
            return null;
        }

        String nom = normalitzaNom(dades[1]);
        if (nom.equals("NOM NO VÀLID!")) {
            return null;
        }

        int preu;
        int estoc;
        try {
            preu = Integer.parseInt(dades[2].trim());
            estoc = Integer.parseInt(dades[3].trim());
            if (preu < 0 || estoc < 0) {
                return null;
            }
        } catch (NumberFormatException e) {
            return null;
        }

        return new Vi(ref, nom, preu, estoc);
    }

    @Override
    public String toString() {
        return String.format("\n Vi: %s\n Referència: %s\n Preu: %d\n Estoc: %d", nom, ref, preu, estoc);
    }
}