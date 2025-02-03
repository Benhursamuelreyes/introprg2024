 /* 
  * En aquest exercici iniciarem el desenvolupament d'una biblioteca que anomenarem
  * UtilTaula amb utilitats per manipular taules.
  */
 public class DigitArt {
    public static char[][] construeix1() {
        return new char[][] {
                {'·', '·', '·', '·', '·'},
                {'·', 'X', 'X', '·', '·'},
                {'·', '·', 'X', '·', '·'},
                {'·', '·', 'X', '·', '·'},
                {'·', '·', 'X', '·', '·'},
                {'·', 'X', 'X', 'X', '·'},
                {'·', '·', '·', '·', '·'}
        };
    }

    public static char[][] construeix2() {
        return new char[][] {
                {'·', '·', '·', '·', '·', '·'},
                {'·', 'X', 'X', 'X', 'X', '·'},
                {'·', '·', '·', '·', 'X', '·'},
                {'·', 'X', 'X', 'X', 'X', '·'},
                {'·', 'X', '·', '·', '·', '·'},
                {'·', 'X', 'X', 'X', 'X', '·'},
                {'·', '·', '·', '·', '·', '·'},
        };
    }

    public static char[][] construeix3() {
        return new char[][] {
                {'·', '·', '·', '·', '·', '·'},
                {'·', 'X', 'X', 'X', 'X', '·'},
                {'·', '·', '·', '·', 'X', '·'},
                {'·', 'X', 'X', 'X', 'X', '·'},
                {'·', '·', '·', '·', 'X', '·'},
                {'·', 'X', 'X', 'X', 'X', '·'},
                {'·', '·', '·', '·', '·', '·'},
        };
    }
    public static void mostraResultat(char[][] origen, char[][] resultat) {
    for (int i = 0; i < origen.length; i++) {
        String filaOrigen = new String(origen[i]);
        String filaResultat = new String(resultat[i]);

        // Imprimim la fila original i la fila resultant
        System.out.println(filaOrigen + " -> " + filaResultat);
    }
    }
    public static void processaCaracter(char ch) {
        char[][] origen;
        switch (ch) {
            case '1': origen = construeix1();
                      break;
            case '2': origen = construeix2();
                      break;
            case '3': origen = construeix3();
                      break;
            default: return;
        }
        char[][] desti = UtilTaula.substitueix(origen, 'X', ch);
        mostraResultat(origen, desti);
        System.out.println();
    }
    public static void processaArgument(String arg) {
    for (int i = 0; i < arg.length(); i++) {
        char ch = arg.charAt(i);
        processaCaracter(ch);
    }   
    }
    public static void main(String[] args){
        if (args.length == 0) {
            System.out.println("Cal proporcionar almenys un argument.");
            return;
        }
    
        for (int i = 0; i < args.length; i++) {
            processaArgument(args[i]);
        }
    }
}