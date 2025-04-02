/* Crea una classe anomenada DemoCrides que, disposi d'un main() que en ser executat generi exactament el següent per sortida estàndard: */

public class DemoCrides {
    public static void main(String[] args) {
        Feli feli = new Feli();
        Gat gat = new Gat();
        GatRenat renat = new GatRenat();

        feli.netejaUrpes();
        gat.netejaUrpes();
        renat.netejaUrpes();

        gat.miola();
        renat.miola();

        Menjar menjar = new Menjar("bacallà");
        renat.menja(menjar);
    }
}
