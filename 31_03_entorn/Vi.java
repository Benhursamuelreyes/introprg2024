public class Vi {
    private static String NOVALID = "NOM NO VÀLID!";
    private final String nom;
    private int preu;
    private int estoc;

    public Vi(String nom, int preu) {
        this(nom, preu, 0);
    }

    public Vi(String nom, int preu, int estoc) {
        String nomNormalitzat = normalitzaNom(nom);
        if (nomNormalitzat.equals(NOVALID)) {
            this.nom = nomNormalitzat;
        } else {
            this.nom = nomNormalitzat;
        }
        
        this.preu = (preu < 0) ? -1 : preu;
        this.estoc = (estoc < 0) ? -1 : estoc;
    }

    public String getNom() {
        return nom;
    }

    public int getPreu() {
        return preu;
    }

    public void setPreu(int preu) {
        if (preu >= 0) {
            this.preu = preu;
        }
    }

    public int getEstoc() {
        return estoc;
    }

    public void setEstoc(int estoc) {
        if (estoc >= 0) {
            this.estoc = estoc;
        }
    }

    public boolean esValid() {
        return !nom.equals(NOVALID) && preu >= 0 && estoc >= 0;
    }

    public static String normalitzaNom(String nom) {
        if (nom == null) return NOVALID;
        
        int start = 0;
        int end = nom.length();
        
        while (start < end && nom.charAt(start) == ' ') start++;
        while (end > start && nom.charAt(end-1) == ' ') end--;
        
        if (start >= end) return NOVALID;
        
        StringBuilder normalitzat = new StringBuilder();
        boolean espaiAnterior = false;
        
        for (int i = start; i < end; i++) {
            char c = nom.charAt(i);
            if (c == ' ') {
                if (!espaiAnterior) {
                    normalitzat.append(c);
                    espaiAnterior = true;
                }
            } else {
                normalitzat.append(c);
                espaiAnterior = false;
            }
        }
        
        return normalitzat.toString();
    }

    @Override
    public String toString() {
        return String.format("\n    Vi: %s\n    Preu: %d\n    Estoc: %d\n", nom, preu, estoc);
    }
}