public class Ascensor {
    private int pis = -1;
    private String moviment = "aturat";
    public String getMoviment() {
        return moviment;
    }
    public int getPis() {
        return pis;
    }
    public void setMoviment(String nouMoviment) {
        String movimentNormalitzat = nouMoviment.toLowerCase();
        
        if (movimentNormalitzat.equals("pujant") || 
            movimentNormalitzat.equals("baixant") || 
            movimentNormalitzat.equals("aturat")) {
            moviment = movimentNormalitzat;
        }
    }
    public void setPis(int nouPis) {
        if (nouPis >= 0 && nouPis <= 10) {
            pis = nouPis;
        }
    }
    public boolean esAbaix() {
        return pis == -1;
    }
    public boolean esAdalt() {
        return pis == 10;
    }
    public boolean esAturat() {
        return moviment.equals("aturat");
    }
    public boolean esEnMoviment() {
        return !esAturat();
    }
    public boolean esPujant() {
        return moviment.equals("pujant");
    }
    public boolean esBaixant() {
        return moviment.equals("baixant");
    }
    public String comEsta() {
        return String.format("%s al pis %d", moviment, pis);
    }
}
