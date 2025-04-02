/* En aquest exercici implementarem un nou gat, l'amic Garfield.
Per poder-ho encabir en el nostre ecosistema de gats, ens tocarà fer alguns canvis.
Un dels primers canvis és els gats hauran de disposar d'un nom. El nom es guardarà en la propietat nom i definirem Gat de manera que no pugui instanciar-se sense nom. */

public class UsaGats {
    public static void main(String[] args) {
        Gat[] gats = new Gat[] {
            new Gat("Misifú"),
            new GatRenat(),
            new Garfield()
        };
        for (Gat gat: gats) {
            System.out.println("Entrenant el gat " + gat.getNom());
            System.out.println(gat.getNom() + " diu: "+ gat.seu());
            System.out.println(gat.getNom() + " diu: "+ gat.aixecat());
            System.out.println(gat.getNom() + " diu: "+ gat.aixecat());
            System.out.println(gat.getNom() + " diu: "+ gat.estirat());
            System.out.println();
        }
    }
}
