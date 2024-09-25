/*
 * Aquest programa demana el nom i el primer cognom als usuaris
 * i els mostra un missatge amistós.
 *
 * El programa no controla valors no adequats d'entrada
 */
public class NomCognom {
    public static void main(String[] args) {

        // obté el nom
        System.out.println("Nom?");
        String nom = "Renat";

        // obté el cognom
        System.out.println("Primer cognom?");
        String cognom = "Taner";

        // Mostra resultat
        System.out.println("Ei " + nom + ", tinc una amiga que també és " +  cognom + ".");
    }
}