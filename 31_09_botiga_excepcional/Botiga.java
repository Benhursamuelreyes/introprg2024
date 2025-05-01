public class Botiga {
    private static final int DEFAULT_MAX_VINS = 10;
    private Vi[] vins;
    private int indexRecorregut;

    public Botiga() {
        this(DEFAULT_MAX_VINS);
    }

    public Botiga(int maxVins) {
        if (maxVins < 1) {
            throw new IllegalArgumentException("No es pot crear una botiga amb menys d'un vi");
        }
        vins = new Vi[maxVins];
    }

    public void iniciaRecorregut() {
        this.indexRecorregut = 0;
    }

    public Vi getSeguent() {
        while (indexRecorregut < vins.length) {
            Vi vi = vins[indexRecorregut++];
            if (vi != null) {
                return vi;
            }
        }
        return null;
    }

    public Vi cerca(String nom) {
        if (nom == null) {
            throw new IllegalArgumentException("La referència no pot ser null");
        }
        
        String nomNormalitzat = Vi.normalitzaNom(nom);
        if (nomNormalitzat.equals("NOM NO VÀLID!")) {
            return null;
        }

        for (Vi vi : vins) {
            if (vi != null && vi.getNom().equalsIgnoreCase(nomNormalitzat)) {
                return vi;
            }
        }
        return null;
    }

    public Vi afegeix(Vi nouVi) throws BotigaException {
        if (nouVi == null) {
            throw new IllegalArgumentException("El vi no pot ser null");
        }
        if (!nouVi.esValid()) {
            throw new IllegalArgumentException("El vi ha de ser vàlid");
        }

        String nomNormalitzat = Vi.normalitzaNom(nouVi.getNom());
        if (cerca(nomNormalitzat) != null) {
            throw new IllegalArgumentException("Referència de vi repetida");
        }

        for (int i = 0; i < vins.length; i++) {
            if (vins[i] == null) {
                vins[i] = nouVi;
                return nouVi;
            }
        }

        throw new BotigaException();
    }

    public Vi elimina(String nom) {
        if (nom == null) {
            throw new IllegalArgumentException("La referència no pot ser null");
        }

        Vi viTrobat = cerca(nom);
        if (viTrobat == null) {
            throw new IllegalArgumentException("La instància a eliminar ha d'estar present");
        }
        if (viTrobat.getEstoc() > 0) {
            throw new IllegalArgumentException("El vi a eliminar no pot tenir estoc");
        }

        for (int i = 0; i < vins.length; i++) {
            if (vins[i] != null && vins[i].getNom().equalsIgnoreCase(nom)) {
                Vi viEliminat = vins[i];
                vins[i] = null;
                return viEliminat;
            }
        }
        return null;
    }
}