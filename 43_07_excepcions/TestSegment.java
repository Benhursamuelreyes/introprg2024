import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestSegment {
    @Test
    public void constructorPerDefecte() {
        Segment s = new Segment();
        assertEquals(new Punt(0, 0), s.getP1());
        assertEquals(new Punt(0, 0), s.getP2());
    }
    
    @Test
    public void constructorAmbParametres() {
        Punt p1 = new Punt(2, 3);
        Punt p2 = new Punt(4, 5);
        Segment s = new Segment(p1, p2);
        assertEquals(p1, s.getP1());
        assertEquals(p2, s.getP2());
    }
    
    @Test
    public void testLongitud() {
        Segment s = new Segment(new Punt(2, 0), new Punt(5, 0));
        assertEquals(3.0, s.longitud(), 0.0001);
    }
}