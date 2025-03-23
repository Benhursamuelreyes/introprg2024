/*
 * Crea una nova versió de l'exercici anterior, de manera que el constructor i el setter de 
 * posició defineixin el mateix nom pel paràmetre que especifica la posició que per la 
 * propietat. És a dir, les signatures seran:

 */

public class GatRenat {
    private int vides = 7;
    private String posicio = "estirat";
    public GatRenat(int vides, String posicio) {
        setVides(vides);
        setPosicio(posicio);
    }
    public String getPosicio() {
        return posicio;
    }
    public void setPosicio(String poicio) {
        if (poicio.equals("estirat") || poicio.equals("assegut") || poicio.equals("dret")) {
            this.posicio = poicio;
        }
    }
    public int getVides() {
        return vides;
    }
    public void setVides(int novesVides) {
        if (novesVides >= 0)  {
            vides = novesVides;
        }
    }
    @Override
    public String toString() {
        return String.format("Vides: %d. Posició: %s", vides, posicio);
    }
    public static void main(String[] args) {
        System.out.println(new GatRenat(7, "dret"));
    }
}