public class GatRenat {
    private String posicio;
    private UllDeGat ullDret;
    private UllDeGat ullEsquerre;

    public GatRenat() {
        this("estirat");
    }
    public GatRenat(String posicio) {
        this.posicio = posicio;
        this.ullDret = new UllDeGat();
        this.ullEsquerre = new UllDeGat();
        configurarUllsSegonsPosicio();
    }

    public UllDeGat getUllDret() {
        return new UllDeGat(ullDret.esObert());
    }

    public UllDeGat getUllEsquerre() {
        return new UllDeGat(ullEsquerre.esObert());
    }

    public String getPosicio() {
        return posicio;
    }

    public void configurarUllsSegonsPosicio() {
        switch (this.posicio) {
            case "dret":
                ullDret.obret();
                ullEsquerre.obret();
                break;
            case "assegut":
                ullDret.obret();
                ullEsquerre.tancat();
                break;
            case "estirat":
                ullDret.tancat();
                ullEsquerre.tancat();
                break;
        }
    }

    public String aixecat() {
        posicio = "dret";
        ullDret.obret();
        ullEsquerre.obret();
        return posicio;
    }

    public String seu() {
        posicio = "assegut";
        ullDret.obret();
        ullEsquerre.tancat();
        return posicio;
    }

    public String estirat() {
        posicio = "estirat";
        ullDret.tancat();
        ullEsquerre.tancat();
        return posicio;
    }

    public static void main(String[] args) {
        GatRenat renat = new GatRenat();
        UllDeGat ullDret = renat.getUllDret();
        UllDeGat ullEsquerre = renat.getUllEsquerre();
        System.out.printf("Quan està %s: %b + %b%n",
                renat.getPosicio(),
                renat.getUllDret().esObert(),
                renat.getUllEsquerre().esObert());
        renat.seu();
        System.out.printf("Quan està %s: %b + %b%n",
                renat.getPosicio(),
                renat.getUllDret().esObert(),
                renat.getUllEsquerre().esObert());
        renat.aixecat();
        System.out.printf("Quan està %s: %b + %b%n",
                renat.getPosicio(),
                renat.getUllDret().esObert(),
                renat.getUllEsquerre().esObert());
    }
}
