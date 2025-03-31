public class GatRenat {
    private Picarol picarol;
    private String posicio;

    public GatRenat() {
        this.picarol = null;
        this.posicio = "estirat";
    }

    public GatRenat(String posicio) {
        this.picarol = null;
        this.posicio = posicio;
    }

    public void setPosicio(String posicio) {
        this.posicio = posicio;
    }

    public boolean hiHaPicarol() {
        return this.picarol != null;
    }

    public Picarol agafaPicarol(Picarol picarol) {
        Picarol anterior = this.picarol;
        this.picarol = picarol;
        return anterior;
    }

    public Picarol deixaPicarol() {
        Picarol actual = this.picarol;
        this.picarol = null;
        return actual;
    }

    public String aixecat() {
        if ("dret".equals(this.posicio)) {
            return "passo de fer res";
        }
        if (this.picarol != null) {
            this.picarol.sona();
        }
        this.posicio = "dret";
        return "ja m'aixeco";
    }

    public String seu() {
        if ("assegut".equals(this.posicio)) {
            return "passo de fer res";
        }
        if (this.picarol != null) {
            this.picarol.sona();
        }
        this.posicio = "assegut";
        return "ja m'assec";
    }

    public String estirat() {
        if ("estirat".equals(this.posicio)) {
            return "passo de fer res";
        }
        if (this.picarol != null) {
            this.picarol.sona();
        }
        this.posicio = "estirat";
        return "ja m'estiro";
    }
}