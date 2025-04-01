public class GatRenat extends Gat {
    public boolean esViu() {
        return getVides() > 0;
    }

    public boolean esDret() {
        return "dret".equals(getPosicio());
    }

    public boolean esAssegut() {
        return "assegut".equals(getPosicio());
    }

    public boolean esEstirat() {
        return "estirat".equals(getPosicio());
    }

    public String aixecat() {
        if (esDret()) {
            return "passo de fer res";
        }
        setPosicio("dret");
        return "ja m'aixeco";
    }

    public String seu() {
        if (esAssegut()) {
            return "passo de fer res";
        }
        setPosicio("assegut");
        return "ja m'assec";
    }

    public String estirat() {
        if (esEstirat()) {
            return "passo de fer res";
        }
        setPosicio("estirat");
        return "ja m'estiro";
    }
}