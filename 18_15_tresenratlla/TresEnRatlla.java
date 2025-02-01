

public class TresEnRatlla {
    public static void main(String[] args) {
        char[][] taulell = {
            {'·', '·', '·'},
            {'·', '·', '·'},
            {'·', '·', '·'}
        };
        char jugadorActual = 'X';

        System.out.println("Comença el joc");

        while (true) {
            mostraTaulell(taulell);
            System.out.println(jugadorActual + "?");
            String entrada = Entrada.readLine();

            if (entrada.equalsIgnoreCase("a")) {
                System.out.println(jugadorActual + " abandona");
                break;
            }

            if (entrada.length() != 2 || !Character.isDigit(entrada.charAt(0)) || !Character.isDigit(entrada.charAt(1))) {
                System.out.println("Coordenades no vàlides");
                continue;
            }

            int fila = entrada.charAt(0) - '0';
            int columna = entrada.charAt(1) - '0';

            if (fila < 0 || fila >= 3 || columna < 0 || columna >= 3) {
                System.out.println("Coordenades no vàlides");
                continue;
            }

            if (casellaOcupada(taulell, fila, columna)) {
                System.out.println("Casella ocupada");
                continue;
            }

            taulell[fila][columna] = jugadorActual;

            if (jugadorGuanya(taulell, jugadorActual)) {
                mostraTaulell(taulell);
                System.out.println(jugadorActual + " guanya");
                break;
            }

            if (hiHaEmpat(taulell)) {
                mostraTaulell(taulell);
                System.out.println("Empat");
                break;
            }

            jugadorActual = (jugadorActual == 'X') ? 'O' : 'X';
        }
    }

    public static void mostraTaulell(char[][] taulell) {
        for (char[] fila : taulell) {
            for (char casella : fila) {
                System.out.print(casella);
            }
            System.out.println();
        }
    }

    public static boolean casellaOcupada(char[][] taulell, int fila, int columna) {
        return taulell[fila][columna] != '·';
    }

    public static boolean jugadorGuanya(char[][] taulell, char jugador) {
        for (int i = 0; i < 3; i++) {
            if ((taulell[i][0] == jugador && taulell[i][1] == jugador && taulell[i][2] == jugador) ||
                (taulell[0][i] == jugador && taulell[1][i] == jugador && taulell[2][i] == jugador)) {
                return true;
            }
        }
        return (taulell[0][0] == jugador && taulell[1][1] == jugador && taulell[2][2] == jugador) ||
               (taulell[0][2] == jugador && taulell[1][1] == jugador && taulell[2][0] == jugador);
    }

    public static boolean hiHaEmpat(char[][] taulell) {
        for (char[] fila : taulell) {
            for (char casella : fila) {
                if (casella == '·') {
                    return false;
                }
            }
        }
        return true;
    }
}
