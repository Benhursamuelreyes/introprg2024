public class Garfield extends Gat {
    public Garfield() {
        super("Garfield", 9, "estirat");
    }

    @Override
    public void setVides(int vides) {
        if (vides >= 0 && vides <= 9) {
            super.setVides(vides);
        }
    }

    @Override
    public String aixecat() {
        if (esDret()) {
            return "passo de fer res";
        }
        if (!esAssegut()) {
            return "Bai Maitea, bai";
        }
        setPosicio("dret");
        return "ja m'aixeco";
    }

    @Override
    public String seu() {
        if (esAssegut()) {
            return "passo de fer res";
        }
        setPosicio("assegut");
        return "ja m'assec";
    }

    @Override
    public String estirat() {
        if (esEstirat()) {
            return "passo de fer res";
        }
        if (!esAssegut()) {
            return "Bai Maitea, bai";
        }
        setPosicio("estirat");
        return "ja m'estiro";
    }
}