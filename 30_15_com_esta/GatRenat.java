public class GatRenat {
    private int vides = 7;
    private String posicio = "estirat";
    public boolean esViu() {
        return vides > 0;
    }
    public boolean esDret() {
        return posicio.equals("dret");
    }
    public boolean esAssegut() {
        return posicio.endsWith("assegut");
    }
    public boolean esEstirat() {
        return posicio.endsWith("estirat");
    }
    public void setPosicio(String nouPosicio) {
        if (nouPosicio.equals("dret") || nouPosicio.equals("assegut") || nouPosicio.equals("estirat")) {
            posicio = nouPosicio.toLowerCase();
        }
    }
    public void setVides(int nouVides) {
        vides = nouVides;
    }
    public String getPosicio() {
        return posicio;
    }
    public int getVides() {
        return vides;
    }
}
