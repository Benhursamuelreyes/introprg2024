public class Gat {
    private int vides;
    private String posicio;

    public void setVides(int vides) {
        if (vides >= 0)  {
            this.vides = vides;
        }
    }

    public void setPosicio(String posicio) {
        if (posicio.equals("estirat") || posicio.equals("assegut") || posicio.equals("dret")) {
            this.posicio = posicio;
        }
    }

    public int getVides() {
        return vides;
    }

    public String getPosicio() {
        return posicio;
    }
}