public class GatRenat extends Gat {
    public boolean esViu() {
        return getVides() > 0;
    }

    public boolean esDret() {
        return getPosicio().equals("dret");
    }

    public boolean esAssegut() {
        return getPosicio().equals("assegut");
    }

    public boolean esEstirat() {
        return getPosicio().equals("estirat");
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