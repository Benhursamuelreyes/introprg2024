public class Vi {
    private static String NOVALID = "NOM NO VÀLID!";
    private final String ref;
    private String nom;
    private int preu;
    private int estoc;
    private String lloc;
    private String origen;
    private String tipus;
    private String collita;

    public Vi(String ref, String nom, int preu, int estoc, String lloc, String origen, String tipus, String collita) {
        this.ref = normalitzaString(ref);
        this.nom = normalitzaString(nom);
        this.preu = preu < 0 ? -1 : preu;
        this.estoc = estoc < 0 ? -1 : estoc;
        this.lloc = normalitzaString(lloc);
        this.origen = normalitzaString(origen);
        this.tipus = normalitzaString(tipus);
        this.collita = normalitzaString(collita);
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

    public int getEstoc() {
        return estoc;
    }

    public String getLloc() {
        return lloc;
    }

    public String getOrigen() {
        return origen;
    }

    public String getTipus() {
        return tipus;
    }

    public String getCollita() {
        return collita;
    }

    public void setPreu(int preu) {
        if (preu >= 0) {
            this.preu = preu;
        }
    }

    public void setEstoc(int estoc) {
        if (estoc >= 0) {
            this.estoc = estoc;
        }
    }

    public void setLloc(String lloc) {
        String normalizada =normalitzaString(lloc);
        this.lloc = normalizada;
    }

    public boolean esValid() {
        return !ref.equals(NOVALID) &&
               !nom.equals(NOVALID) &&
               !lloc.equals(NOVALID) &&
               !origen.equals(NOVALID) &&
               !tipus.equals(NOVALID) &&
               !collita.equals(NOVALID) &&
               preu >= 0 &&
               estoc >= 0;
    }

    public static String normalitzaString(String entrada) {
        if (entrada == null) return NOVALID;
        
        int start = 0;
        int end = entrada.length();
        
        while (start < end && entrada.charAt(start) == ' ') start++;
        while (end > start && entrada.charAt(end-1) == ' ') end--;
        
        if (start >= end) return NOVALID;
        
        String resultat = "";
        boolean espaiAnterior = false;
        
        for (int i = start; i < end; i++) {
            char c = entrada.charAt(i);
            if (c == ' ') {
                if (!espaiAnterior) {
                    resultat += " ";
                    espaiAnterior = true;
                }
            } else {
                resultat += c;
                espaiAnterior = false;
            }
        }
        
        return resultat;
    }

    @Override
    public String toString() {
        return String.format(
            "\n    Ref: %s\n    Nom: %s\n    Preu: %d\n    Estoc: %d\n    Lloc: %s\n    D.O.: %s\n    Tipus: %s\n    Collita: %s\n",
            ref, nom, preu, estoc, lloc, origen, tipus, collita
        );

    }

    public String[] aArrayString() {
        return new String[] {
            ref,
            nom,
            Integer.toString(preu),
            Integer.toString(estoc),
            lloc,
            origen,
            tipus,
            collita
        };
    }

    public static Vi deArrayString(String[] dades) {
        if (dades == null || dades.length != 8) {
            return null;
        }

        String ref = dades[0];
        String nom = dades[1];
        String preuStr = dades[2];
        String estocStr = dades[3];
        String lloc = dades[4];
        String origen = dades[5];
        String tipus = dades[6];
        String collita = dades[7];

        if (!esEnterValid(preuStr) || !esEnterValid(estocStr)) {
            return null;
        }

        int preu = Integer.parseInt(preuStr);
        int estoc = Integer.parseInt(estocStr);

        Vi vi = new Vi(ref, nom, preu, estoc, lloc, origen, tipus, collita);
        return vi.esValid() ? vi : null;
    }

    public static boolean esEnterValid(String valor) {
        if (valor == null) return false;
        valor = valor.trim();
        if (valor.isEmpty()) return false;
        for (int i = 0; i < valor.length(); i++) {
            char c = valor.charAt(i);
            if (i == 0 && c == '-') {
                if (valor.length() == 1) return false;
            } else if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
}