import java.util.List;

class Recopilador {
    private final java.util.Map<Adressa, java.util.List<java.lang.String>> adreces = new java.util.HashMap<Adressa, java.util.List<java.lang.String>>();
    private static final String SEPARADORS = "[\\s\\[{(<>})\\],;:'\"=|/\\!?]";

    public int processa(String nomFitxer, String text) {
        int comptador = 0;
        String[] tokens = text.split(SEPARADORS);
        for (String token : tokens) {
            if (token.isEmpty()) continue;
            try {
                Adressa addr = Adressa.fromString(token);
                if (!adreces.containsKey(addr)) {
                    adreces.put(addr, new java.util.ArrayList<java.lang.String>());
                }
                if (!adreces.get(addr).contains(nomFitxer)) {
                    adreces.get(addr).add(nomFitxer);
                    comptador++;
                }
            } catch (IllegalArgumentException e) {
                // Ignora tokens no vàlids
            }
        }
        return comptador;
    }

    public List<Adressa> getAdrecess() {
        List<Adressa> llista = new java.util.ArrayList<Adressa>(adreces.keySet());
        java.util.Collections.sort(llista);
        return llista;
    }

    public List<String> getNoms(Adressa addr) {
        List<String> noms = new java.util.ArrayList<java.lang.String>(adreces.get(addr));
        java.util.Collections.sort(noms);
        return noms;
    }
}