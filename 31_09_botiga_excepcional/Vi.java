public class Vi {
    private final String ref;
    private final String nom;
    private final String lloc;
    private int preu;
    private int estoc;

    // Constructores
    public Vi(String ref, String nom, String lloc, int preu) {
        this(ref, nom, lloc, preu, 0);
    }

    public Vi(String ref, String nom, String lloc, int preu, int estoc) {
        this.ref = ref;
        this.nom = normalitzaNom(nom);
        this.lloc = normalitzaLloc(lloc);
        this.preu = (preu < 0) ? -1 : preu;
        this.estoc = (estoc < 0) ? -1 : estoc;
    }

    public String getRef() {
        return ref;
    }

    public String getNom() {
        return nom;
    }
    
    public String getLloc() {
        return lloc;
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
        return !ref.isBlank() && 
               !nom.equals("NOM NO VÀLID!") && 
               !lloc.equals("LLOC NO VÀLID!") && 
               preu >= 0 && estoc >= 0;
    }

    public static String normalitzaNom(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            return "NOM NO VÀLID!";
        }
        return nom.trim().replaceAll("\\s+", " ");
    }

    public static String normalitzaLloc(String lloc) {
        if (lloc == null || lloc.trim().isEmpty()) return "LLOC NO VÀLID!";
        return lloc.trim().replaceAll("\\s+", " ");
    }


    public String[] aArrayString() {
        return new String[]{this.ref, this.nom, this.lloc, String.valueOf(this.preu), String.valueOf(this.estoc)};
    }

    public static Vi deArrayString(String[] dades) {
        if (dades == null || dades.length != 5) return null;

        String ref = dades[0].trim();
        if (ref.isEmpty()) return null;

        String nom = normalitzaNom(dades[1]);
        if (nom.equals("NOM NO VÀLID!")) return null;

        String lloc = normalitzaLloc(dades[2]);
        if (lloc.equals("LLOC NO VÀLID!")) return null;

        try {
            int preu = Integer.parseInt(dades[3].trim());
            int estoc = Integer.parseInt(dades[4].trim());
            if (preu < 0 || estoc < 0) return null;
            return new Vi(ref, nom, lloc, preu, estoc);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return String.format("\n Vi: %s\n Referència: %s\n Lloc: %s\n Preu: %d\n Estoc: %d", nom, ref, lloc, preu, estoc);
    }
}