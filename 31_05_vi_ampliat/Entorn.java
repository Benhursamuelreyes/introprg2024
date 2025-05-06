/*
 * Després de la reunió, hem trobat què necessitem gestionar les següents característiques
 * dels vins:
 * 
 * ref: la referència del vi dins la botiga
 * 
 * Segons ens explica la Sra. Estrella, la referència és única per cada vi. Ella té una
 * codificació particular que forma amb part del nom del vi, l'anyada (o collita) i un
 * valor seqüencial. Per exemple "ROURABLA20200232". De moment ens ha dit que no ens hem de 
 * preocupar gaire de com està format. La impressió és que donar-los nom és una tasca que 
 * li agrada força i no ens la voldrà fer automatitzar de moment.
 * 
 * nom: el nom del vi (com fins ara)
 * preu: el preu del vi (com fins ara)
 * estoc: la quantitat disponible del vi (com fins ara)
 * lloc: la localització del vi dins el celler (nou)
 * La manera de codificar la localització de les ampolles és, a l'igual que passava amb la
 * referència, un misteri. Ens trobem codis tan curiosos com ara "P02E03N55D". No ens 
 * sorprèn que la nostra clienta comenci a tenir dificultats per recordar on deixa les 
 * ampolles! El seu magatzem és un intricat laberint ple de passadissos, estants i nivells. 
 * La Sra. Estrella els assigna un lloc a les ampolles a mida que li arriben, normalment 
 * allà on hi trobava espai, i la seva antiga memòria prodigiosa li permetia recordar on es 
 * trobaven. Ara el Tomet serà l'encarregat de registrar a l'aplicació que estem fent el 
 * lloc on deixa els diferents vins, de manera que una consulta ràpida a l'aplicació p
 * ermetrà la Sra. Estrella localitzar cada ampolla.
 * 
 * origen: la denominació d'origen del vi, també D. O.. (nou)
 * 
 * tipus: el tipus de vi (nou)
 * collita: l'any de collita del vi (nou)
 * Tot i sent un any, la codificarem com un String ja que no sembla que hàgim d'aprofitar 
 * les propietats d'un enter i preveiem que ens resultarà més fàcil de programar d'aquesta 
 * manera.
 * 
 * N'hi moltes més característiques, algunes tan importants com el celler o la varietat, 
 * però la nostra clienta ha prioritzat temps a completesa. «Si ho continueu fent tan bé», 
 * ens diu amb la seva rialleta astuta, la Sra. Estrella, «ja me les afegireu més endavant».
 */

import java.io.*;

public class Entorn {
    private static final Botiga botiga = new Botiga();
    private static final String FITXER_DADES = "botiga.csv";
    private static boolean dadesModificades = false;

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
        mostraComiat();
        if (dadesModificades) {
            guardarDades();
        }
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
        String ref = nom.replaceAll("\\s+", "").toUpperCase() + System.currentTimeMillis();
        String lloc = "P00E00N00D";
        String origen = "Desconegut";
        String tipus = "Negre";
        String collita = "2023";
        Vi nouVi = new Vi(ref, nom, preu, estoc, lloc, origen, tipus, collita);
        Vi resultat = botiga.afegeix(nouVi);
    if (resultat == null) {
        System.out.println("ERROR: no s'ha pogut afegir");
    } else {
        dadesModificades = true;
        System.out.println("Introduït:" + nouVi);
    }

    }

    private static void processaCerca() {
        System.out.print("ref> ");
        String ref = Entrada.readLine().trim();
        if (ref.isEmpty()) {
            Vi plantilla = creaPlantillaCerca();
            if (plantilla == null) return;
            Vi viTrobat = botiga.cerca(plantilla);
            if (viTrobat == null) {
                System.out.println("No trobat");
            } else {
                System.out.println("Trobat:" + viTrobat);
            }
        } else if (ref.equals("!")) {
            return;
        } else {
            Vi viTrobat = botiga.cerca(ref);
            if (viTrobat == null) {
                System.out.println("No trobat");
            } else {
                System.out.println("Trobat:" + viTrobat);
            }
        }
    }
    
    private static Vi creaPlantillaCerca() {
        System.out.print("nom> ");
        String nom = Entrada.readLine().trim();
        if (nom.equals("!")) return null;
        System.out.print("preu max.> ");
        String preuStr = Entrada.readLine().trim();
        int preu = preuStr.equals("!") ? -1 : (preuStr.isEmpty() ? -1 : Integer.parseInt(preuStr));
        System.out.print("estoc min.> ");
        String estocStr = Entrada.readLine().trim();
        int estoc = estocStr.equals("!") ? -1 : (estocStr.isEmpty() ? -1 : Integer.parseInt(estocStr));
        System.out.print("lloc> ");
        String lloc = Entrada.readLine().trim();
        if (lloc.equals("!")) return null;
        System.out.print("D.O.> ");
        String origen = Entrada.readLine().trim();
        if (origen.equals("!")) return null;
        System.out.print("tipus> ");
        String tipus = Entrada.readLine().trim();
        if (tipus.equals("!")) return null;
        return new Vi(null, nom.isEmpty() ? null : nom, 
                     preu, estoc, 
                     lloc.isEmpty() ? null : lloc,
                     origen.isEmpty() ? null : origen,
                     tipus.isEmpty() ? null : tipus,
                     null);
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
        dadesModificades = true;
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
                dadesModificades = true;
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
            System.out.println("Referències llegides: " + comptador);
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
        BufferedWriter escriptor = new BufferedWriter(new FileWriter(FITXER_DADES));
        botiga.iniciaRecorregut();
        Vi vi;
        while ((vi = botiga.getSeguent()) != null) {
            String linia = String.join(";", vi.aArrayString());
            escriptor.write(linia);
            escriptor.newLine();
        }
        escriptor.close();
    }
    
    private static boolean existeixFitxer(String nomFitxer) {
        File fitxer = new File(nomFitxer);
        return fitxer.exists();
    }
}