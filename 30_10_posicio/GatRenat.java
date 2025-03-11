/*
 * En aquesta ocasió afegirem al nostre gat Renat la possibilitat d'indicar en quina
 * posició es troba. En concret, podrà estar dret, assegut o estirat.
 * Modifica la definició de la seva classe perquè pugui guardar aquesta informació, fent
 * que inicialment el gat estigui estirat.
 */

public class GatRenat {
    int vides = 7;
    String posicio = "estirat";
    public static void main(String[] args) {
        GatRenat renat = new GatRenat();
        System.out.println("Vides inicials: " + renat.vides);
        System.out.println("Posició inicial: " + renat.posicio);
        renat.posicio = "assegut";
        System.out.println("Posició final: " + renat.posicio);
    }
}
