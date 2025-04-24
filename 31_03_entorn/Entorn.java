
public class Entorn {
    private static final Botiga botiga = new Botiga();

    public static void main(String[] args) {
        mostraBenvinguda();
        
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
        int preu;
        try {
            preu = preuStr.isEmpty() ? 0 : Integer.parseInt(preuStr);
            if (preu < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("ERROR: cal un enter positiu");
            return;
        }
        
        System.out.print("estoc (enter sense estoc)> ");
        String estocStr = Entrada.readLine().trim();
        int estoc;
        try {
            estoc = estocStr.isEmpty() ? 0 : Integer.parseInt(estocStr);
            if (estoc < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("ERROR: cal un enter positiu");
            return;
        }
        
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
        int nouPreu;
        try {
            nouPreu = preuStr.isEmpty() ? viTrobat.getPreu() : Integer.parseInt(preuStr);
            if (nouPreu < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("ERROR: cal un enter positiu");  // Missatge canviat
            return;
        }
        
        System.out.print("estoc (enter " + viTrobat.getEstoc() + ")> ");
        String estocStr = Entrada.readLine().trim();
        int nouEstoc;
        try {
            nouEstoc = estocStr.isEmpty() ? viTrobat.getEstoc() : Integer.parseInt(estocStr);
            if (nouEstoc < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("ERROR: cal un enter positiu");  // Missatge canviat
            return;
        }
        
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
}