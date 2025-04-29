public class Botiga {
    private static final int DEFAULT_MAX_VINS = 10;
    private Vi[] vins;
    private int indexRecorregut;

    public Botiga() {
        this(DEFAULT_MAX_VINS);
    }

    public Botiga(int maxVins) {
        if (maxVins < 1) {
            maxVins = DEFAULT_MAX_VINS;
        }
        vins = new Vi[maxVins];
    }

    public void iniciaRecorregut() {
        this.indexRecorregut = 0;
    }

    public Vi getSeguent() {
        while (indexRecorregut < vins.length) {
            Vi vi = vins[indexRecorregut++];
            if (vi != null) return vi;
        }
        return null;
    }

    public Vi afegeix(Vi vi) {
        if (vi == null || !vi.esValid()) {
            return null;
        }
        String nomNormalitzat = Vi.normalitzaNom(vi.getNom());
        if (cerca(nomNormalitzat) != null) {
            return null;
        }
        for (int i = 0; i < vins.length; i++) {
            if (vins[i] == null) {
                vins[i] = vi;
                return vi;
            }
        }
        return null;
    }

    public Vi elimina(String nom) {
        nom = Vi.normalitzaNom(nom);
        if (nom.equals("NOM NO VÀLID!")) {
            return null;
        }
        Vi viTrobat = cerca(nom);
        if (viTrobat == null) {
            return null;
        }
        if (viTrobat.getEstoc() > 0) {
            return null;
        }
        for (int i = 0; i < vins.length; i++) {
            if (vins[i] != null && vins[i].getNom().equals(nom)) {
                Vi viEliminat = vins[i];
                vins[i] = null;
                return viEliminat;
            }
        }
        return null;
    }

    public Vi cerca(String nom) {
        nom = Vi.normalitzaNom(nom);
        if (nom.equals("NOM NO VÀLID!")) {
            return null;
        }
        for (int i = 0; i < vins.length; i++) {
            Vi vi = vins[i];
            if (vi != null && vi.getNom().equalsIgnoreCase(nom)) {
                return vi;
            }
        }
        for (int i = 0; i < vins.length; i++) {
            Vi vi = vins[i];
            if (vi != null && vi.getNom().equalsIgnoreCase(nom)) {
                return vi;
            }
        }
        return null;
    }
}