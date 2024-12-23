public class InformeText {
    public static void main(String[] args) {
        String vocalsMajuscules = "AÀÈÉÍÏÒÓÚÜ";
        String vocalsMinuscules = "aàèéíïòóúü";

        System.out.println("Text?");
        String text = Entrada.readLine();

        int lletresMajuscules = 0;
        int lletresMinuscules = 0;
        int vocalsMaj = 0;
        int vocalsMin = 0;
        int digits = 0;
        int altresCaracters = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isUpperCase(c)) {
                lletresMajuscules++;
                if (vocalsMajuscules.indexOf(c) >= 0) {
                    vocalsMaj++;
                }
            } else if (Character.isLowerCase(c)) {
                lletresMinuscules++;
                if (vocalsMinuscules.indexOf(c) >= 0) {
                    vocalsMin++;
                }
            } else if (Character.isDigit(c)) {
                digits++;
            } else {
                altresCaracters++;
            }
        }

        int totalLletres = lletresMajuscules + lletresMinuscules;
        int totalVocals = vocalsMaj + vocalsMin;
        int totalCaracters = text.length();

        // Sortida de l'informe
        System.out.println("Informe");
        System.out.println("=======");
        System.out.printf("lletres en majúscules: %d (%.2f%%)%n", lletresMajuscules, 100.0 * lletresMajuscules / totalCaracters);
        System.out.printf("lletres en minúscules: %d (%.2f%%)%n", lletresMinuscules, 100.0 * lletresMinuscules / totalCaracters);
        System.out.printf("total lletres: %d (%.2f%%)%n", totalLletres, 100.0 * totalLletres / totalCaracters);
        System.out.printf("vocals en majúscules: %d (%.2f%%)%n", vocalsMaj, 100.0 * vocalsMaj / totalCaracters);
        System.out.printf("vocals en minúscules: %d (%.2f%%)%n", vocalsMin, 100.0 * vocalsMin / totalCaracters);
        System.out.printf("total vocals: %d (%.2f%%)%n", totalVocals, 100.0 * totalVocals / totalCaracters);
        System.out.printf("digits: %d (%.2f%%)%n", digits, 100.0 * digits / totalCaracters);
        System.out.printf("altres caràcters: %d (%.2f%%)%n", altresCaracters, 100.0 * altresCaracters / totalCaracters);
        System.out.printf("total caràcters: %d%n", totalCaracters);
    }
}
