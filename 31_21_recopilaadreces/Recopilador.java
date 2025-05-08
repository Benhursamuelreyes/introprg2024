import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Recopilador {
    private final Map<Adressa, List<String>> adreces = new HashMap<>();
    private static final String SEPARADORS = "[\\s\\[{(<>})\\],;:'\"=|/\\!?]";

    public int processaFitxer(String nomFitxer, String text) {
        int comptador = 0;
        String[] tokens = text.split(SEPARADORS);

        for (String token : tokens) {
            if (token.isEmpty()) continue;
            try {
                Adressa addr = Adressa.fromString(token);
                adreces.computeIfAbsent(addr, k -> new ArrayList<>());
                List<String> noms = adreces.get(addr);
                if (!noms.contains(nomFitxer)) {
                    noms.add(nomFitxer);
                    comptador++;
                }
            } catch (IllegalArgumentException e) {
                // Ignora tokens no vàlids
            }
        }
        return comptador;
    }

    public List<Adressa> getAdreces() {
        List<Adressa> llista = new ArrayList<>(adreces.keySet());
        Collections.sort(llista);
        return llista;
    }

    public List<String> getFitxersOnApareix(Adressa addr) {
        List<String> noms = new ArrayList<>(adreces.getOrDefault(addr, Collections.emptyList()));
        Collections.sort(noms);
        return noms;
    }
}