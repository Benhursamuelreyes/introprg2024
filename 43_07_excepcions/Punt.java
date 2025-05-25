public class Punt {
    private int[] coord = new int[2];
    
    public Punt() {
        this(0, 0);
    }
    
    public Punt(int x, int y) {
        setX(x);
        setY(y);
    }
    
    public int getX() { return coord[0]; }
    public int getY() { return coord[1]; }
    
    public void setX(int x) {
        if (x < 0) {
            throw new IllegalArgumentException("La coordenada x no pot ser negativa");
        }
        coord[0] = x;
    }
    
    public void setY(int y) {
        if (y < 0) {
            throw new IllegalArgumentException("La coordenada y no pot ser negativa");
        }
        coord[1] = y;
    }
    
    public void suma(Punt p) {
        int novaX = coord[0] + p.coord[0];
        int novaY = coord[1] + p.coord[1];
        
        if (novaX < 0 || novaY < 0) {
            throw new IllegalArgumentException("La suma resultant no pot tenir coordenades negatives");
        }
        
        coord[0] = novaX;
        coord[1] = novaY;
    }
    
    @Override
    public String toString() {
        return String.format("Punt(%d, %d)", coord[0], coord[1]);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Punt other = (Punt) obj;
        return coord[0] == other.coord[0] && coord[1] == other.coord[1];
    }
    
    @Override
    public int hashCode() {
        return 31 * coord[0] + coord[1];
    }
}