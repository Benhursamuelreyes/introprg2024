public class UtilTaula {
    public static char[][] substitueix(char[][] taula, char inici, char fi) {
        int files = taula.length;
        int columnes = taula[0].length;

        char[][] resultat = new char[files][columnes];

        for (int i = 0; i < files; i++) {
            for (int j = 0; j < columnes; j++) {
                if (taula[i][j] == inici) {
                    resultat[i][j] = fi;
                } else {
                    resultat[i][j] = taula[i][j];
                }
            }
        }

        return resultat;
    }
}