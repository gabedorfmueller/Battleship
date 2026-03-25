package battleship;

import org.junit.Test;
import static org.junit.Assert.*;

public class CoordinateTest {

    @Test
    public void testEquality() {
        Coordinate a = new Coordinate(1, 2);
        Coordinate b = new Coordinate(1, 2);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }
}