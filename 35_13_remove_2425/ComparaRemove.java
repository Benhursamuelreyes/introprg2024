import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;

/*
    Aquest programa realitza una comparació de l'operació remove() en
    ArrayList i LinkedList eliminant per l'inici, pel final i pel mig.

    El funcionament de cada prova és el següent:
    - primer s'inicialitza una nova List<Integer> amb la implementació a evaluar.
    - a continuació, s'emplena la llista creada amb enters del 0 a longitud - 1.
    - finalment s'execuita el mètode corresponent que elimina tots els
      valors des de diferents posicions, i retorna el temps invertit.


    En aquesta capçalera, s'inclou un resum dels resultats obtinguts amb les proves
    realitzades per l'autor/autora d'aquest lliurament:

    La longitud escollida ha estat: 100000

    Els resultats obtinguts han estat:

    Primera execució:
    =================

Comparant l'eficiència de les llistes

Comparació quan eliminem sempre de l'inici
test remove(0) LinkedList:                 3764700
test remove(0) ArrayList:               1352161700

Comparació quan eliminem sempre del final
test remove(últim) LinkedList:           39398700
test remove(últim) ArrayList:              813300

Comparació quan eliminem sempre del mig
test remove(mig) LinkedList:            187645100
test remove(mig) ArrayList:             690993400

        Segona execució:
        ================

Comparant l'eficiència de les llistes

Comparació quan eliminem sempre de l'inici
test remove(0) LinkedList:                 3638800
test remove(0) ArrayList:               1365773100

Comparació quan eliminem sempre del final
test remove(últim) LinkedList:           40001600
test remove(últim) ArrayList:              806100

Comparació quan eliminem sempre del mig
test remove(mig) LinkedList:            186724300
test remove(mig) ArrayList:             691870000

        Tercera execució:
        =================

Comparant l'eficiència de les llistes

Comparació quan eliminem sempre de l'inici
test remove(0) LinkedList:                 3695200
test remove(0) ArrayList:               1360501500

Comparació quan eliminem sempre del final
test remove(últim) LinkedList:           39685300
test remove(últim) ArrayList:              801500

Comparació quan eliminem sempre del mig
test remove(mig) LinkedList:            187332400
test remove(mig) ArrayList:             692741700

        Resultats
        =========

========== ===================== ==================== ====================
**prova**  **linkedList**         **ArrayList**        **resultat**
---------- --------------------- -------------------- --------------------
inici       3.7 ms                1359.5 ms            368 vegades més ràpid LinkedList
final       39.7 ms                0.8 ms              50 vegades més ràpid ArrayList
mig        187.2 ms               691.9 ms             4 vegades més ràpid LinkedList
========== ===================== ==================== ====================

    Per calcular cada columna:

    * la cel·la (1, 1) correspon al temps mig de la implementació LinkedList eliminant des de l'inici
      Es calcula sumant els valors obtinguts a les tres execucions i dividint-los per 3

    * el resultat per la fila inici indica quantes vegades és més ràpid un que l'altre. Per fer-ho, dividim
      el valor més gran pel més petit i arrodonim a l'enter.

    Conclusions
    ===========

    En vistes als resultats, en cas que hagi de fer servir una List per eliminar molts valors, escolliré LinkedList o ArrayList depenent de la posició d'eliminació:
    - Per eliminar de l'inici: LinkedList
    - Per eliminar del final: ArrayList
    - Per eliminar del mig: LinkedList (encara que la diferència és menor)
*/

public class ComparaRemove {
    private static int longitud;
    private static List<Integer> llista;

    private static void emplenaLLista() {
        for (int i = 0; i < longitud; i++) {
            llista.add(i);
        }
    }

    private static long testRemove0() {
        long tempsInicial = System.nanoTime();
        while (!llista.isEmpty()) {
            llista.remove(0);
        }
        return System.nanoTime() - tempsInicial;
    }

    private static long testRemove() {
        long tempsInicial = System.nanoTime();
        while (!llista.isEmpty()) {
            llista.remove(llista.size() - 1);
        }
        return System.nanoTime() - tempsInicial;
    }

    private static long testRemoveMig() {
        long tempsInicial = System.nanoTime();
        while (!llista.isEmpty()) {
            llista.remove(llista.size() / 2);
        }
        return System.nanoTime() - tempsInicial;
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Error: Cal proporcionar un argument (longitud de la llista)");
            System.exit(1);
        }
        
        try {
            longitud = Integer.parseInt(args[0]);
            if (longitud < 100000) {
                System.err.println("Error: La longitud ha de ser com a mínim 100000");
                System.exit(1);
            }
        } catch (NumberFormatException e) {
            System.err.println("Error: L'argument ha de ser un nombre enter");
            System.exit(1);
        }

        System.out.println("Comparant l'eficiència de les llistes");
        System.out.println();

        System.out.println("Comparació quan eliminem sempre de l'inici");
        llista = new LinkedList<Integer>();
        emplenaLLista();
        System.out.printf("test remove(0) LinkedList:     %20d%n", testRemove0());
        llista = new ArrayList<Integer>();
        emplenaLLista();
        System.out.printf("test remove(0) ArrayList:      %20d%n", testRemove0());
        System.out.println();

        System.out.println("Comparació quan eliminem sempre del final");
        llista = new LinkedList<Integer>();
        emplenaLLista();
        System.out.printf("test remove(últim) LinkedList: %20d%n", testRemove());
        llista = new ArrayList<Integer>();
        emplenaLLista();
        System.out.printf("test remove(últim) ArrayList:  %20d%n", testRemove());
        System.out.println();

        System.out.println("Comparació quan eliminem sempre del mig");
        llista = new LinkedList<Integer>();
        emplenaLLista();
        System.out.printf("test remove(mig) LinkedList:   %20d%n", testRemoveMig());
        llista = new ArrayList<Integer>();
        emplenaLLista();
        System.out.printf("test remove(mig) ArrayList:    %20d%n", testRemoveMig());
        System.out.println();
    }
}