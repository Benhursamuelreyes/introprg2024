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
        indexRecorregut = 0;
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

    public Vi afegeix(Vi vi) {
        if (vi == null || !vi.esValid()) {
            return null;
        }
        if (cerca(vi.getRef()) != null) {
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

    public Vi elimina(String ref) {
        String normalizedRef = Vi.normalitzaString(ref);
        if (normalizedRef == null) {
            return null;
        }
        Vi viTrobat = cerca(normalizedRef);
        if (viTrobat == null || viTrobat.getEstoc() > 0) {
            return null;
        }
        for (int i = 0; i < vins.length; i++) {
            if (vins[i] != null && vins[i].getRef().equalsIgnoreCase(normalizedRef)) {
                Vi viEliminat = vins[i];
                vins[i] = null;
                return viEliminat;
            }
        }
        return null;
    }

    public Vi cerca(String ref) {
        String normalizedRef = Vi.normalitzaString(ref);
        if (normalizedRef == null) {
            return null;
        }
        for (Vi vi : vins) {
            if (vi != null && vi.esValid() && vi.getRef().equalsIgnoreCase(normalizedRef)) {
                return vi;
            }
        }
        return null;
    }

    public Vi cerca(Vi plantilla) {
        if (plantilla == null) {
            return null;
        }
        for (Vi vi : vins) {
            if (vi == null) {
                continue;
            }
            boolean trobat = true;
            String pRef = plantilla.getRef();
            if (pRef != null) {
                trobat = false;
            }
            String pNom = plantilla.getNom();
            if (pNom != null) {
                trobat = false;
            }
            int pPreu = plantilla.getPreu();
            if (pPreu != -1) {
                trobat = false;
            }
            int pEstoc = plantilla.getEstoc();
            if (pEstoc != -1) {
                trobat = false;
            }
            String pLloc = plantilla.getLloc();
            if (pLloc != null) {
                trobat = false;
            }
            String pOrigen = plantilla.getOrigen();
            if (pOrigen != null) {
                trobat = false;
            }
            String pTipus = plantilla.getTipus();
            if (pTipus != null) {
                trobat = false;
            }
            String pCollita = plantilla.getCollita();
            if (pCollita != null) {
                trobat = false;
            }
            if (trobat) {
                return vi;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Botiga  b = new Botiga();
        b.afegeix(new Vi("LLUMALBA20200001", "Llum d'Alba Blanc", 1750, 12, "P02E03N55D", "Priorat", "blanc", "2020"));

        Vi vi = b.cerca(new Vi(
           null , null, -1, -1, null, null, null, null));

        System.out.println(vi);
    }

    
}
//CARPATHI20180021;Carpathia Negre;3450;6;P23E01N43D;Montsant;negre;2018