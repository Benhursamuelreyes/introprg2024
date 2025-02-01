/* 
 * Tornem a considerar l'exercici del tres en ratlla
 * En aquesta ocasió representarem tot el taulell, no amb variables separades fila0, fila1 i fila2, sinó amb una taula de caràcters.
 */
public class TresEnRatlla {
    public static void main(String[] args){
        // declaració del taulell
        char[][] taulell = new char[3][3];

        // inicialització de la fila 0
        taulell[0][0] = '·';

        // inicialització de la resta de files
        taulell[0][1] = 'O';
        taulell[0][2] = 'O';
        taulell[1][0] = '·';
        taulell[1][1] = 'X';
        taulell[1][2] = '·';
        taulell[2][0] = '·';
        taulell[2][1] = '·';
        taulell[2][2] = 'X';

        // mostra la posició inicial del taulell
        System.out.println("La posició inicial del taulell:");
        mostraFila(taulell[0]);     // mostra la línia 0
        mostraFila(taulell[1]);     // mostra la línia 1
        mostraFila(taulell[2]);     // mostra la línia 2

        // demana coordenades del moviment del jugador X
        System.out.println("Fila del següent moviment?");
        int fila = Integer.parseInt(Entrada.readLine());
        System.out.println("Columna del següent moviment?");
        int columna = Integer.parseInt(Entrada.readLine());

        // marquem el nou moviment
        if (fila < 0 || fila >= 3 || columna < 0 || columna >= 3) {
            System.out.println("Coordenades incorrectes");
        } else if (taulell[fila][columna] != '·') {
            System.out.println("Posició ocupada");
        } else {
            taulell[fila][columna] = 'X';
        }


        // tornem a mostrar el taulell
        System.out.println("La posició final del taulell:");
        mostraTaulell(taulell);
    }

    // mostra el contingut de la fila per sortida estàndard
    public static void mostraFila(char[] fila) {
        for (int col = 0; col < fila.length; col++) {
            System.out.print(fila[col]);
        }
        System.out.println();
    }
    public static void mostraTaulell(char[][] taulell) {
        for (int i = 0; i < taulell.length; i++) {
            for (int j = 0; j < taulell[i].length; j++) {
                System.out.print(taulell[i][j]);
            }
            System.out.println();
        }
    }

}