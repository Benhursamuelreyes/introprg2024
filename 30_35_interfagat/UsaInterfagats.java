public class UsaInterfagats {
    public static void main(String[] args) {
        GatRenat renat = new GatRenat();
        Garfield garfield = new Garfield();
        GatSalvatge gatSalvatge = new GatSalvatge();
        Gat gargamel = new Gat("Gargamel");
        Gat[] gats = { renat, garfield, gatSalvatge, gargamel };
        AnimalDeCompanyia[] animalsDeCompanyia = { renat, garfield };
        Ensinistrable[] ensinistrables = { renat };
        EsserViu[] essersVius = {renat, garfield, gatSalvatge, gargamel };

        System.out.println("Comprovem els mètodes de ensinistrable");
        System.out.println("======================================");
        for (Ensinistrable ensinistrable: ensinistrables) {
            System.out.println(ensinistrable.aixecat());
            System.out.println(ensinistrable.esDret());
            System.out.println(ensinistrable.seu());
            System.out.println(ensinistrable.esAssegut());
            System.out.println(ensinistrable.estirat());
            System.out.println(ensinistrable.esEstirat());
        }

        System.out.println();
        System.out.println("Comprovem els mètodes d'AnimalDeCompanyia");
        System.out.println("=========================================");
        for (AnimalDeCompanyia animal: animalsDeCompanyia) {
            System.out.println(animal.deixatEstimar());
        }

        System.out.println();
        System.out.println("Comprovem els mètodes d'Esser viu");
        System.out.println("=================================");
        for (EsserViu esser: essersVius) {
            System.out.println(esser.esViu());
            System.out.println(esser.mor());
            System.out.println(esser.reviu());
        }

        System.out.println();
        System.out.println("Comprovem els mètodes de Gat");
        System.out.println("============================");
        for (Gat gat: gats) {
            System.out.println(gat.getNom());
            gat.setVides(1);
            System.out.println(gat.reviu());
            System.out.println(gat.mor());
            System.out.println(gat.mor());
            System.out.println(gat.esViu());
            System.out.println(gat.reviu());
            System.out.println(gat.getVides());
        }
    }
}
