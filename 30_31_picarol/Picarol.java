public class Picarol {
    private int cops;

    public Picarol() {
        this.cops = 0;
    }

    public void sona() {
        System.out.println("clink-clink");
        this.cops++;
    }

    public int vegades() {
        return this.cops;
    }
}
