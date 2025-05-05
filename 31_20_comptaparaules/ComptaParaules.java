/*
 * Desenvolupa un lloro que vagi demanant frases per entrada estàndard fins rebre la cadena
 * en blanc o només formada per espais.
 * 
 * Per cada paraula dins la frase, indicarà el nombre de cops que la paraula ha aparegut
 * fins el moment.
 */

import java.util.HashMap;
import java.util.Map;

public class ComptaParaules {
    private static final Map<Character, Character> accentsMap = new HashMap<>();
    static {
        accentsMap.put('à', 'a');
        accentsMap.put('á', 'a');
        accentsMap.put('è', 'e');
        accentsMap.put('é', 'e');
        accentsMap.put('í', 'i');
        accentsMap.put('ï', 'i');
        accentsMap.put('ò', 'o');
        accentsMap.put('ó', 'o');
        accentsMap.put('ú', 'u');
        accentsMap.put('ü', 'u');
        accentsMap.put('ç', 'c');
    }

    public static void main(String[] args) {
        Map<String, Integer> comptadorParaules = new HashMap<>();
        System.out.println("Ves introduint frases. Enter per finalitzar.");
        while (true) {
            String linia = Entrada.readLine().trim();
            if (linia.isEmpty()) break;
            String[] paraules = linia.split("\\s+");
            for (String paraula : paraules) {
                String neteja = netejarParaula(paraula);
                String normalitzada = normalitzarParaula(neteja);
                if (normalitzada.isEmpty()) continue;
                comptadorParaules.put(normalitzada, comptadorParaules.getOrDefault(normalitzada, 0) + 1);
                System.out.printf("%s -> %d%n", normalitzada, comptadorParaules.get(normalitzada));
            }
        }
        System.out.println("adéu");
    }

    private static String netejarParaula(String paraula) {
        return paraula
                .replaceAll("^[^\\p{L}\\p{N}]", "")
                .replaceAll("[^\\p{L}\\p{N}]$", "");
    }

    private static String normalitzarParaula(String paraula) {
        paraula = paraula.toLowerCase();
        StringBuilder sb = new StringBuilder();
        for (char c : paraula.toCharArray()) {
            char substitut = accentsMap.getOrDefault(c, c);
            sb.append(substitut);
        }
        return sb.toString();
    }
}