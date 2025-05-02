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

    public Vi cerca(String ref) {
        if (ref == null) {
            throw new IllegalArgumentException("La referència no pot ser null");
        }
        
        String refNormalitzada = Vi.normalitzaString(ref);
        if (refNormalitzada.equals("VALOR NO VÀLID!")) {
            return null;
        }

        for (Vi vi : vins) {
            if (vi != null && vi.getRef().equalsIgnoreCase(refNormalitzada)) {
                return vi;
            }
        }
        return null;
    }

    public Vi cerca(Vi plantilla) {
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

    private boolean coincideAmbPlantilla(Vi vi, Vi plantilla) {
        return (plantilla.getRef() == null || plantilla.getRef().equalsIgnoreCase(vi.getRef())) &&
               (plantilla.getNom() == null || plantilla.getNom().equalsIgnoreCase(vi.getNom())) &&
               (plantilla.getOrigen() == null || plantilla.getOrigen().equalsIgnoreCase(vi.getOrigen())) &&
               (plantilla.getLloc() == null || plantilla.getLloc().equalsIgnoreCase(vi.getLloc())) &&
               (plantilla.getTipus() == null || plantilla.getTipus().equalsIgnoreCase(vi.getTipus())) &&
               (plantilla.getCollita() == null || plantilla.getCollita().equalsIgnoreCase(vi.getCollita())) &&
               (plantilla.getPreu() <= 0 || plantilla.getPreu() == vi.getPreu()) &&
               (plantilla.getEstoc() <= 0 || plantilla.getEstoc() == vi.getEstoc());
    }

    public boolean estaBuida() {
        iniciaRecorregut();
        return getSeguent() == null;
    }
}