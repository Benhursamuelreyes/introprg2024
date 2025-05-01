/*
 * 
 */

public class Hora {
    private int hores;
    private int minuts;
    private int segons;

    public Hora() {
        this.hores = 0;
        this.minuts = 0;
        this.segons = 0;
    }

    public Hora(int hores, int minuts, int segons) {
        setHores(hores);
        setMinuts(minuts);
        setSegons(segons);
    }

    public int getHores() {
        return hores;
    }

    public int getMinuts() {
        return minuts;
    }

    public int getSegons() {
        return segons;
    }

    public void setHores(int hores) {
        if (hores < 0 || hores > 23) {
            throw new IllegalArgumentException("hores fora de rang: " + hores);
        }
        this.hores = hores;
    }

    public void setMinuts(int minuts) {
        if (minuts < 0 || minuts > 59) {
            throw new IllegalArgumentException("minuts fora de rang: " + minuts);
        }
        this.minuts = minuts;
    }
    
    public void setSegons(int segons) {
        if (segons < 0 || segons > 59) {
            throw new IllegalArgumentException("segons fora de rang: " + segons);
        }
        this.segons = segons;
    }

    @Override
    public String toString() {
        return String.format("%d:%02d:%02d", hores, minuts, segons);
    }
}
