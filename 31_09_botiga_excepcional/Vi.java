public class Vi {
    private final String ref;
    private final String nom;
    private String origen;
    private String lloc;
    private String tipus;
    private String collita;
    private int preu;
    private int estoc;

    public Vi(String ref, String nom, String origen, String lloc, String tipus, String collita, int preu) {
        this(ref, nom, origen, lloc, tipus, collita, preu, 0);
    }

    public Vi(String ref, String nom, String origen, String lloc, String tipus, String collita, int preu, int estoc) {
        this.ref = ref;
        this.nom = normalitzaNom(nom);
        this.origen = normalitzaOrigen(origen);
        this.lloc = normalitzaLloc(lloc);
        this.tipus = normalitzaTipus(tipus);
        this.collita = normalitzaCollita(collita);
        this.preu = (preu < 0) ? -1 : preu;
        this.estoc = (estoc < 0) ? -1 : estoc;
    }

    public Vi(String ref, String nom, int preu, int estoc, String origen, String lloc, String tipus, String collita) {
        this(ref, nom, origen, lloc, tipus, collita, preu, estoc);
    }


    public String getRef() { return ref; }
    public String getNom() { return nom; }
    public String getOrigen() { return origen; }
    public String getLloc() { return lloc; }
    public String getTipus() { return tipus; }
    public String getCollita() { return collita; }
    public int getPreu() { return preu; }
    public int getEstoc() { return estoc; }

    public void setPreu(int nouPreu) {
        if (nouPreu >= 0) this.preu = nouPreu;
    }
    public void setEstoc(int nouEstoc) {
        if (nouEstoc >= 0) this.estoc = nouEstoc;
    }

    public void setLloc(String nouLloc) {
        String llocNormalitzat = normalitzaLloc(nouLloc);
        if (!llocNormalitzat.equals("LLOC NO VÀLID!")) {
            this.lloc = llocNormalitzat;
        }
    }

    public boolean esValid() {
        return !ref.isBlank() && 
               !nom.equals("NOM NO VÀLID!") && 
               !origen.equals("ORIGEN NO VÀLID!") &&
               !lloc.equals("LLOC NO VÀLID!") &&
               !tipus.equals("TIPUS NO VÀLID!") &&
               !collita.equals("COLLITA NO VÀLIDA!") && 
               preu >= 0 && 
               estoc >= 0;
    }

    public static String normalitzaNom(String nom) {
        if (nom == null || nom.trim().isEmpty()) return "NOM NO VÀLID!";
        return nom.trim().replaceAll("\\s+", " ");
    }
    public static String normalitzaOrigen(String origen) {
        if (origen == null || origen.trim().isEmpty()) return "ORIGEN NO VÀLID!";
        return origen.trim().replaceAll("\\s+", " ");
    }
    public static String normalitzaLloc(String lloc) {
        if (lloc == null || lloc.trim().isEmpty()) return "LLOC NO VÀLID!";
        return lloc.trim().replaceAll("\\s+", " ");
    }
    public static String normalitzaTipus(String tipus) {
        if (tipus == null || tipus.trim().isEmpty()) return "TIPUS NO VÀLID!";
        return tipus.trim().replaceAll("\\s+", " ");
    }
    public static String normalitzaCollita(String collita) {
        if (collita == null || collita.trim().isEmpty()) return "COLLITA NO VÀLIDA!";
        return collita.trim().replaceAll("\\s+", " ");
    }

    public String[] aArrayString() {
        return new String[]{
            ref, nom, origen, lloc, tipus, collita,
            String.valueOf(preu), String.valueOf(estoc)
        };
    }

    public static Vi deArrayString(String[] dades) {
        if (dades == null || dades.length != 8) return null;

        String ref = dades[0].trim();
        if (ref.isEmpty()) return null;

        String nom = normalitzaNom(dades[1]);
        if (nom.equals("NOM NO VÀLID!")) return null;

        String origen = normalitzaOrigen(dades[2]);
        if (origen.equals("ORIGEN NO VÀLID!")) return null;

        String lloc = normalitzaLloc(dades[3]);
        if (lloc.equals("LLOC NO VÀLID!")) return null;

        String tipus = normalitzaTipus(dades[4]);
        if (tipus.equals("TIPUS NO VÀLID!")) return null;

        String collita = normalitzaCollita(dades[5]);
        if (collita.equals("COLLITA NO VÀLIDA!")) return null;

        try {
            int preu = Integer.parseInt(dades[6].trim());
            int estoc = Integer.parseInt(dades[7].trim());
            if (preu < 0 || estoc < 0) return null;
            return new Vi(ref, nom, origen, lloc, tipus, collita, preu, estoc);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static String normalitzaString(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return "VALOR NO VÀLID!";
        }
        return valor.trim().replaceAll("\\s+", " ");
    }

    public Vi cerca(Vi[] vins, Vi plantilla) {
        if (plantilla == null) {
            throw new IllegalArgumentException("La plantilla no pot ser null");
        }
        
        if (!plantilla.esValid()) {
            return null;
        }

        for (Vi vi : vins) {
            if (vi != null && coincideAmbPlantilla(vi, plantilla)) {
                return vi;
            }
        }
        return null;
    }

    private static boolean coincideAmbPlantilla(Vi vi, Vi plantilla) {
        return (plantilla.getRef() == null || plantilla.getRef().equalsIgnoreCase(vi.getRef())) &&
               (plantilla.getNom() == null || plantilla.getNom().equalsIgnoreCase(vi.getNom())) &&
               (plantilla.getOrigen() == null || plantilla.getOrigen().equalsIgnoreCase(vi.getOrigen())) &&
               (plantilla.getLloc() == null || plantilla.getLloc().equalsIgnoreCase(vi.getLloc())) &&
               (plantilla.getTipus() == null || plantilla.getTipus().equalsIgnoreCase(vi.getTipus())) &&
               (plantilla.getCollita() == null || plantilla.getCollita().equalsIgnoreCase(vi.getCollita())) &&
               (plantilla.getPreu() <= 0 || plantilla.getPreu() == vi.getPreu()) &&
               (plantilla.getEstoc() <= 0 || plantilla.getEstoc() == vi.getEstoc());
    }

    @Override
    public String toString() {
        return String.format(
            "\n    Vi: %s\n    Referència: %s\n    Origen: %s\n    Lloc: %s\n" +
            "    Tipus: %s\n    Collita: %s\n    Preu: %d\n    Estoc: %d", 
            nom, ref, origen, lloc, tipus, collita, preu, estoc
        );
    }
}