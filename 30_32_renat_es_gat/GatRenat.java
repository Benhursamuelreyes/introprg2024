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
            return "no faig res";
        }
        setPosicio("dret");
        return "m'aixeco";
    }

    public String seu() {
        if (esAssegut()) {
            return "no faig res";
        }
        setPosicio("assegut");
        return "m'assec";
    }

    public String estirat() {
        if (esEstirat()) {
            return "no faig res";
        }
        setPosicio("estirat");
        return "m'estiro";
    }
}