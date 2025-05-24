public class Punt {
    private int x;
    private int y;
    
    public Punt() { this(0, 0); }
    
    public Punt(int x, int y) { this.x = x; this.y = y; }
    
    public int getX() { return x; }
    public int getY() { return y; }
    
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    
    public void suma(Punt p) { this.x += p.x; this.y += p.y; }
    
    @Override
    public String toString() { return String.format("Punt(%d, %d)", x, y); }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Punt other = (Punt) obj;
        return x == other.x && y == other.y;
    }
    
    @Override
    public int hashCode() { return 31 * x + y; }
}