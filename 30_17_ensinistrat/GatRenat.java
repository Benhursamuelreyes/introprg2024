public class GatRenat {
    private int vides = 7;
    private String posicio = "estirat";

    public int getVides() {
        return vides;
    }
    public void setVides(int novesVides) {
        if (novesVides >= 0) {
            vides = novesVides;
        }
    }
    public String getPosicio() {
        return posicio;
    }
    public void setPosicio(String canviarPosicio) {
        if (canviarPosicio.equals("estirat") || canviarPosicio.equals("assegut") || canviarPosicio.equals("dret")) {
            posicio = canviarPosicio;
        }
    }
    public String aixecat() {
        if (posicio.equals("aixecat")) {
            return "ja m'aixeco";
        } else {
            posicio = "aixecat";
            return "m'aixeco";
        }
    }
    public String seu() {
        if (posicio.equals("assegut")) {
            return "ja m'assec";
        } else {
            posicio = "assegut";
            return "m'assec";
        }
    }
    public String estirat() {
        if (posicio.equals("estirat")) {
            return "ja m'estiro";
        } else {
            posicio = "estirat";
            return "m'estiro";
        }
    }
    public boolean esEstirat() {
        return posicio.equals("estirat");
    }

}
