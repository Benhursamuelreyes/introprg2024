import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Recopilador {
    private final Map<Adressa, List<String>> adreces = new HashMap<Adressa, List<String>>();
    private static final String SEPARADORS = "[\\s\\[{(<>})\\],;:'\"=|/\\!?]";

    public int processa(String nomFitxer, String text) {
        int comptador = 0;
        String[] tokens = text.split(SEPARADORS);

        for (String token : tokens) {
            if (token.isEmpty()) continue;
            try {
                Adressa addr = Adressa.fromString(token);
                if (!adreces.containsKey(addr)) {
                    adreces.put(addr, new ArrayList<String>());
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
        List<Adressa> llista = new ArrayList<Adressa>(adreces.keySet());
        Collections.sort(llista);
        return llista;
    }

    public List<String> getNoms(Adressa addr) {
        List<String> noms = new ArrayList<String>(adreces.get(addr));
        Collections.sort(noms);
        return noms;
    }

}