import java.io.*;
import java.nio.file.*;

public class Entorn {
    private static final Botiga botiga = new Botiga();
    private static final String FITXER_DADES = "botiga.csv";

    public static void main(String[] args) {
        mostraBenvinguda();
        carregarDades();
        
        boolean sortir = false;
        while (!sortir) {
            mostraPrompt();
            String comanda = Entrada.readLine().trim();
            
            switch (comanda) {
                case "surt":
                    guardarDades();
                    sortir = true;
                    break;
                case "cerca":
                    processaCerca();
                    break;
                // ... altres casos
                default:
                    if (!comanda.isEmpty()) {
                        mostraErrorComandaDesconeguda();
                    }
            }
        }
        System.out.println("adéu");
    }
    private static void mostraBenvinguda() {
        System.out.println("Celler La Bona Estrella. Escriviu ajuda per veure opcions.");
    }

    private static void mostraPrompt() {
        System.out.print("botiga> ");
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
        System.out.print("referència (enter cancel·la)> ");
        String ref = Entrada.readLine().trim();
        if (ref.isEmpty()) return;
        
        System.out.print("nom (enter cancel·la)> ");
        String nom = Entrada.readLine().trim();
        if (nom.isEmpty()) return;
        
        System.out.print("origen (enter cancel·la)> ");
        String origen = Entrada.readLine().trim();
        if (origen.isEmpty()) return;
        
        System.out.print("lloc (enter cancel·la)> ");
        String lloc = Entrada.readLine().trim();
        if (lloc.isEmpty()) return;
        
        System.out.print("tipus (enter cancel·la)> ");
        String tipus = Entrada.readLine().trim();
        if (tipus.isEmpty()) return;

        System.out.print("collita (enter cancel·la)> ");
    String collita = Entrada.readLine().trim();
    if (collita.isEmpty()) return;
        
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
        
        Vi nouVi = new Vi(ref, nom, origen, lloc, tipus, collita, preu, estoc);
        try {
            botiga.afegeix(nouVi);
            System.out.println("Introduït:" + nouVi);
        } catch (IllegalArgumentException | BotigaException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void processaCerca() {
        System.out.print("ref> ");
        String ref = Entrada.readLine().trim();
        
        if (ref.isEmpty()) {
            System.out.print("nom> ");
            String nom = Entrada.readLine().trim();
            if (nom.isEmpty()) return;
            
            // Cerca per nom
            Vi vi = botiga.cerca(nom);
            if (vi != null) {
                System.out.println("Trobat:");
                System.out.println("    Ref: " + vi.getRef());
                System.out.println("    Nom: " + vi.getNom());
                System.out.println("    Preu: " + vi.getPreu());
                System.out.println("    Estoc: " + vi.getEstoc());
                System.out.println("    Lloc: " + vi.getLloc());
                System.out.println("    D.O.: " + vi.getOrigen());
                System.out.println("    Tipus: " + vi.getTipus());
                System.out.println("    Collita: " + vi.getCollita());
            } else {
                System.out.println("No trobat");
            }
        } else {
            // Cerca per referència
            Vi vi = botiga.cerca(ref);
            if (vi != null) {
                System.out.println("Trobat:");
                // ... mateixa sortida que per cerca per nom
            } else {
                System.out.println("No trobat");
            }
        }
    }

    private static void processaModifica() {
        System.out.print("nom (enter cancel·la)> ");
        String nom = Entrada.readLine().trim();
        if (nom.isEmpty()) return;
        
        try {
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
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void processaElimina() {
        System.out.print("nom (enter cancel·la)> ");
        String nom = Entrada.readLine().trim();
        if (nom.isEmpty()) return;
        
        try {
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
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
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

    private static void carregarDades() {
        if (!Files.exists(Paths.get(FITXER_DADES))) {
            System.out.println("Referències llegides: 0");
            return;
        }
    
        int comptador = 0;
        try (BufferedReader br = Files.newBufferedReader(Paths.get(FITXER_DADES))) {
            String linia;
            while ((linia = br.readLine()) != null) {
                String[] parts = linia.split(";");
                if (parts.length == 8) {
                    try {
                        Vi vi = new Vi(parts[0], parts[1], parts[5], parts[4], 
                                     parts[6], parts[7], 
                                     Integer.parseInt(parts[2]), 
                                     Integer.parseInt(parts[3]));
                        botiga.afegeix(vi);
                        comptador++;
                    } catch (NumberFormatException | BotigaException e) {
                        System.err.println("Error en la línea: " + linia);
                    }
                }
            }
            System.out.println("Referències llegides: " + comptador);
        } catch (IOException e) {
            System.out.println("Referències llegides: 0");
        }
    }
    
    private static void guardarDades() {
        if (botiga.estaBuida()) {
            return;
        }
        BufferedWriter escriptor = null;
        try {
            escriptor = obrirFitxerEscriptura(FITXER_DADES);
            if (escriptor == null) return;
            
            botiga.iniciaRecorregut();
            Vi vi;
            while ((vi = botiga.getSeguent()) != null) {
                String linia = String.join(";", vi.aArrayString());
                escriptor.write(linia);
                escriptor.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error guardant dades: " + e.getMessage());
        } finally {
            tancarFitxer(escriptor);
        }
    }

    private static int getComptadorGuardades() {
        int comptador = 0;
        botiga.iniciaRecorregut();
        while (botiga.getSeguent() != null) {
            comptador++;
        }
        return comptador;
    }
    
    private static boolean existeixFitxer(String nomFitxer) {
        return Files.exists(Paths.get(nomFitxer));
    }

    private static BufferedReader obrirFitxerLectura(String nomFitxer) {
        try {
            return Files.newBufferedReader(Paths.get(nomFitxer));
        } catch (IOException e) {
            System.err.println("Error obrint el fitxer per lectura: " + e.getMessage());
            return null;
        }
    }

    private static BufferedWriter obrirFitxerEscriptura(String nomFitxer) {
        try {
            return Files.newBufferedWriter(Paths.get(nomFitxer));
        } catch (IOException e) {
            System.err.println("Error obrint el fitxer per escriptura: " + e.getMessage());
            return null;
        }
    }

    private static String llegirLinia(BufferedReader lector) {
        try {
            return lector.readLine();
        } catch (IOException e) {
            System.err.println("Error llegint del fitxer: " + e.getMessage());
            return null;
        }
    }

    private static boolean escriureLinia(BufferedWriter escriptor, String linia) {
        try {
            escriptor.write(linia);
            escriptor.newLine();
            return true;
        } catch (IOException e) {
            System.err.println("Error escrivint al fitxer: " + e.getMessage());
            return false;
        }
    }

    private static void tancarFitxer(Closeable fitxer) {
        if (fitxer != null) {
            try {
                fitxer.close();
            } catch (IOException e) {
                System.err.println("Error tancant el fitxer: " + e.getMessage());
            }
        }
    }
}