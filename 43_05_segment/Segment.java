public class Segment {
    private Punt p1;
    private Punt p2;
    
    public Segment() {
        this(new Punt(), new Punt());
    }
    
    public Segment(Punt p1, Punt p2) {
        this.p1 = new Punt(p1.getX(), p1.getY());
        this.p2 = new Punt(p2.getX(), p2.getY());
    }
    
    public Punt getP1() { return p1; }
    public Punt getP2() { return p2; }
    
    public void setP1(Punt p) { this.p1 = new Punt(p.getX(), p.getY()); }
    public void setP2(Punt p) { this.p2 = new Punt(p.getX(), p.getY()); }
    
    public double longitud() {
        return Math.sqrt(Math.pow(p1.getX() - p2.getX(), 2) + 
                         Math.pow(p1.getY() - p2.getY(), 2));
    }
    
    @Override
    public String toString() {
        return String.format("Segment(%s, %s)", p1, p2);
    }
}