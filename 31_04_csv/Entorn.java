import java.io.*;
import java.nio.file.*;

public class Entorn {
    private static final Botiga botiga = new Botiga();
    private static final String FITXER_DADES = "botiga.csv";

    public static void main(String[] args) throws IOException {
        mostraBenvinguda();
        carregarDades();
        boolean sortir = false;
        while (!sortir) {
            mostraPrompt();
            String comanda = Entrada.readLine().trim();
            
            switch (comanda) {
                case "surt":
                    sortir = true;
                    break;
                case "ajuda":
                    mostraAjuda();
                    break;
                case "afegeix":
                    processaAfegeix();
                    break;
                case "cerca":
                    processaCerca();
                    break;
                case "modifica":
                    processaModifica();
                    break;
                case "elimina":
                    processaElimina();
                    break;
                case "":
                    break;
                default:
                    mostraErrorComandaDesconeguda();
            }
        }
        guardarDades();
        mostraComiat();
    }

    private static void mostraBenvinguda() {
        System.out.println("Celler La Bona Estrella. Escriviu ajuda per veure opcions.");
    }

    private static void mostraPrompt() {
        System.out.print("botiga> ");
    }

    private static void mostraComiat() {
        System.out.println("adéu");
    }

    private static void mostraAjuda() {
        System.out.println("Comandes disponibles:");
        System.out.println("ajuda");
        System.out.println("cerca");
        System.out.println("afegeix");
        System.out.println("modifica");
        System.out.println("elimina");
        System.out.println("surt");
    }

    private static void mostraErrorComandaDesconeguda() {
        System.out.println("ERROR: comanda no reconeguda. Escriviu ajuda per ajuda");
    }

    private static void processaAfegeix() {
        System.out.print("nom (enter cancel·la)> ");
        String nom = Entrada.readLine().trim();
        if (nom.isEmpty()) return;
        System.out.print("preu (en cèntims)> ");
        String preuStr = Entrada.readLine().trim();
        if (!esEnterPositiu(preuStr)) {
            System.out.println("ERROR: cal un enter positiu");
            return;
        }
        int preu = preuStr.isEmpty() ? 0 : Integer.parseInt(preuStr);
        System.out.print("estoc (enter sense estoc)> ");
        String estocStr = Entrada.readLine().trim();
        if (!esEnterPositiu(estocStr)) {
            System.out.println("ERROR: cal un enter positiu");
            return;
        }
        int estoc = estocStr.isEmpty() ? 0 : Integer.parseInt(estocStr);
        Vi nouVi = new Vi(nom, preu, estoc);
        Vi resultat = botiga.afegeix(nouVi);
        if (resultat == null) {
            System.out.println("ERROR: no s'ha pogut afegir");
        } else {
            System.out.println("Introduït:" + nouVi);
        }
    }

    private static void processaCerca() {
        System.out.print("nom (enter cancel·la)> ");
        String nom = Entrada.readLine().trim();
        if (nom.isEmpty()) return;
        Vi viTrobat = botiga.cerca(nom);
        if (viTrobat == null) {
            System.out.println("No trobat");
        } else {
            System.out.println("Trobat:" + viTrobat);
        }
    }

    private static void processaModifica() {
        System.out.print("nom (enter cancel·la)> ");
        String nom = Entrada.readLine().trim();
        if (nom.isEmpty()) return;
    
        Vi viTrobat = botiga.cerca(nom);
        if (viTrobat == null) {
            System.out.println("No trobat");
            return;
        }
        System.out.print("preu (enter " + viTrobat.getPreu() + ")> ");
        String preuStr = Entrada.readLine().trim();
        if (!esEnterPositiu(preuStr)) {
            System.out.println("ERROR: cal un enter positiu");
            return;
        }
        int nouPreu = preuStr.isEmpty() ? viTrobat.getPreu() : Integer.parseInt(preuStr);
        System.out.print("estoc (enter " + viTrobat.getEstoc() + ")> ");
        String estocStr = Entrada.readLine().trim();
        if (!esEnterPositiu(estocStr)) {
            System.out.println("ERROR: cal un enter positiu");
            return;
        }
        int nouEstoc = estocStr.isEmpty() ? viTrobat.getEstoc() : Integer.parseInt(estocStr);
        viTrobat.setPreu(nouPreu);
        viTrobat.setEstoc(nouEstoc);
        System.out.println("Modificat:" + viTrobat);
    }

    private static void processaElimina() {
        System.out.print("nom (enter cancel·la)> ");
        String nom = Entrada.readLine().trim();
        if (nom.isEmpty()) return;
        Vi viTrobat = botiga.cerca(nom);
        if (viTrobat == null) {
            System.out.println("No trobat");
            return;
        }
        System.out.println("A eliminar:" + viTrobat);
        System.out.print("Segur?> ");
        String confirmacio = Entrada.readLine().trim();
        if (confirmacio.equalsIgnoreCase("sí") || confirmacio.equalsIgnoreCase("si")) {
            Vi eliminat = botiga.elimina(nom);
            if (eliminat == null) {
                System.out.println("Error: no s'ha pogut eliminar");
            } else {
                System.out.println("Eliminat");
            }
        } else {
            System.out.println("No eliminat");
        }
    }

    private static boolean esEnterPositiu(String input) {
        if (input == null || input.isEmpty()) return true;
        for (int i = 0; i < input.length(); i++) {
            if (!Character.isDigit(input.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static void carregarDades() throws IOException {
        int comptador = 0;
        if (!existeixFitxer(FITXER_DADES)) {
            System.out.println("Referències llegides: 0");
            return;
        }
        BufferedReader lector = new BufferedReader(new FileReader(FITXER_DADES));
        String linia;
        while ((linia = lector.readLine()) != null) {
            String[] dades = linia.split(";");
            Vi vi = Vi.deArrayString(dades);
            if (vi != null && botiga.afegeix(vi) != null) {
                comptador++;
            }
        }
        lector.close();
        System.out.println("Referències llegides: " + comptador);
    }

    private static void guardarDades() throws IOException {
        int comptador = 0;
        BufferedWriter escriptor = new BufferedWriter(new FileWriter(FITXER_DADES));
        botiga.iniciaRecorregut();
        Vi vi;
        while ((vi = botiga.getSeguent()) != null) {
            String linia = String.join(";", vi.aArrayString());
            escriptor.write(linia);
            escriptor.newLine();
            comptador++;
        }
        escriptor.close();
        System.out.println("Referències guardades: " + comptador);
    }

    private static boolean existeixFitxer(String nomFitxer) {
        return new File(nomFitxer).exists();
    }
}