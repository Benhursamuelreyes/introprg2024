import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class TestPunt {
    @Test
    public void constructor() {
        // comprova que Punt() pugui ser cridat
        new Punt();
    }

    @Test
    public void constructorDefecteXZero() {
        // comprova que Punt() deixi a 0 la propietat x de Punt
        Punt p = new Punt();
        Assertions.assertEquals(0, p.getX());
    }

    @Test
    public void constructorDefecteYZero() {
        // comprova que Punt() deixi a 0 la propietat x de Punt
        Punt p = new Punt();
        Assertions.assertEquals(p.getY(), 0);
    }

    @Test
    public void setX42() {
        Punt p = new Punt();
        p.setX(42);
        Assertions.assertEquals(42, p.getX());
    }

    @Test
    public void setY42() {
        Punt p = new Punt();
        p.setY(42);
        Assertions.assertEquals(42, p.getY());
    }

    @Test
    public void constructorAmbParametres() {
        Punt p = new Punt(5, 7);
        Assertions.assertEquals(5, p.getX());
        Assertions.assertEquals(7, p.getY());
    }


    @Test
    public void sumaPunts() {
        Punt p1 = new Punt(2, 3);
        Punt p2 = new Punt(4, 5);
        
        p1.suma(p2);
        
        Assertions.assertEquals(6, p1.getX());
        Assertions.assertEquals(8, p1.getY());
    }
}