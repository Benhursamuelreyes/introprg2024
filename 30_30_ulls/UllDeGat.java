public class UllDeGat {
    private boolean obert;

    public UllDeGat() {
        this.obert = false;
    }

    public UllDeGat(boolean obert) {
        this.obert = obert;
    }

    public void obret() {
        this.obert = true;
    }

    public void tancat() {
        this.obert = false;
    }

    public boolean esObert() {
        return obert;    
    }
}