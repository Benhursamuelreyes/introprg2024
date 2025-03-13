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
        if (canviarPosicio.equals("estirat") || canviarPosicio.equals("assegut") || canviarPosicio.equals("dret") || !canviarPosicio.isEmpty()) {
            posicio = canviarPosicio;
        }
    }
}