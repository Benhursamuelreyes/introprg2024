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

    public String[] aArrayString() {
        return new String[] {this.nom,String.valueOf(this.preu),String.valueOf(this.estoc)};
    }

    public static Vi deArrayString(String[] dades) {
        if (dades == null || dades.length != 3) {
            return null;
        }
        String nom = dades[0].trim();
        if (nom.isEmpty()) return null;
        if (!esEnterValid(dades[1])) return null;
        if (!esEnterValid(dades[2])) return null;
        int preu = Integer.parseInt(dades[1].trim());
        int estoc = Integer.parseInt(dades[2].trim());
        if (preu < 0 || estoc < 0) return null;
        return new Vi(nom, preu, estoc);
    }

    public static boolean esEnterValid(String valor) {
        if (valor == null) return false;
        valor = valor.trim();
        if (valor.isEmpty()) return false;
        
        for (int i = 0; i < valor.length(); i++) {
            char c = valor.charAt(i);
            if (i == 0 && c == '-') continue;
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }
}