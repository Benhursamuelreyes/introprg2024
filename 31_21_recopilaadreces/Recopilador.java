import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Recopilador {
    private final Map<Adressa, Set<String>> adreces = new HashMap<>();
    private static final String SEPARADORS = "[\\s\\[{(<>})\\],;:'\"=|/\\!?]";

    public int processa(String nomFitxer, String text) {
        if (text == null) return 0;
        int comptador = 0;
        String[] tokens = text.split(SEPARADORS);
        for (String token : tokens) {
            if (token.isEmpty()) continue;
            try {
                Adressa addr = Adressa.fromString(token);
                adreces.putIfAbsent(addr, new HashSet<>());
                if (adreces.get(addr).add(nomFitxer)) {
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

    public List<String> getNoms(Adressa addr) {
        Set<String> noms = adreces.get(addr);
        if (noms == null) return new ArrayList<>();
        List<String> llista = new ArrayList<>(noms);
        Collections.sort(llista);
        return llista;
    }
}