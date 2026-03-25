package battleship;

import org.junit.Test;
import static org.junit.Assert.*;

public class ShipTest {

    @Test
    public void testShipSinksAfterAllHits() {
        Ship ship = new Ship(2);
        Coordinate c1 = new Coordinate(0, 0);
        Coordinate c2 = new Coordinate(0, 1);
        ship.addCoordinate(c1);
        ship.addCoordinate(c2);

        ship.registerHit(c1);
        assertFalse(ship.isSunk());

        ship.registerHit(c2);
        assertTrue(ship.isSunk());
    }
}