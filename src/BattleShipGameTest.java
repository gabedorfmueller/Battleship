package battleship;

import org.junit.Test;
import static org.junit.Assert.*;

public class BattleShipGameTest {

    @Test
    public void testGameStartsWithZeroCounters() {
        BattleShipGame game = new BattleShipGame();
        assertEquals(0, game.getMissInRow());
        assertEquals(0, game.getStrikeCount());
        assertEquals(0, game.getTotalHit());
        assertEquals(0, game.getTotalMiss());
    }
}