public class GatRenat extends Gat implements Ensinistrable, AnimalDeCompanyia {
    private String posicio;

    public GatRenat() {
        super("Renat");
        this.posicio = "estirat";
    }

    public GatRenat(String posicio) {
        super("Renat");
        this.posicio = posicio;
    }

    public String getPosicio() {
        return posicio;
    }

    @Override
    public boolean esDret() {
        return "dret".endsWith(posicio);
    }

    @Override
    public boolean esAssegut() {
        return "assegut".equals(posicio);
    }

    @Override
    public boolean esEstirat() {
        return "estirat".equals(posicio);
    }

    @Override
    public String aixecat() {
        if (!esDret()) {
            posicio = "dret";
            return "ja m'aixeco";
        } else {
            return "passo de fer res";
        }
    }

    @Override
    public String seu() {
        if (!esAssegut()) {
            posicio = "assegut";
            return "ja m'assec";
        } else {
            return "passo de fer res";
        }
    }

    @Override
    public String estirat() {
        if (!esEstirat()) {
            posicio = "estirat";
            return "ja m'estiro";
        } else {
            return "passo de fer res";
        }
    }

    @Override
    public String deixatEstimar() {
        return "em deixo estimar";
    }
}
