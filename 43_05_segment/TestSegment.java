import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestSegment {
    @Test
    public void constructorPerDefecte() {
        Segment s = new Segment();
        assertAll(
            () -> assertEquals(new Punt(0, 0), s.getP1()),
            () -> assertEquals(new Punt(0, 0), s.getP2())
        );
    }
    
    @Test
    public void constructorAmbParametres() {
        Punt p1 = new Punt(2, 3);
        Punt p2 = new Punt(4, 5);
        Segment s = new Segment(p1, p2);
        
        assertAll(
            () -> assertEquals(p1, s.getP1()),
            () -> assertEquals(p2, s.getP2())
        );
    }
    
    @Test
    public void testLongitud() {
        Segment s = new Segment(new Punt(2, 3), new Punt(4, 5));
        assertEquals(2.828427, s.longitud(), 0.000001);
    }
    
    @Test
    public void testSetters() {
        Segment s = new Segment();
        Punt p1 = new Punt(1, 2);
        Punt p2 = new Punt(3, 4);
        
        s.setP1(p1);
        s.setP2(p2);
        
        assertAll(
            () -> assertEquals(p1, s.getP1()),
            () -> assertEquals(p2, s.getP2())
        );
    }
    
    @Test
    public void testToString() {
        Segment s = new Segment(new Punt(1, 2), new Punt(3, 4));
        assertEquals("Segment(Punt(1, 2), Punt(3, 4))", s.toString());
    }
}