package battleship;

import org.junit.Test;
import static org.junit.Assert.*;

public class ShipPlacerTest {

    @Test
    public void testShipsPlacedWithoutOverlap() {
        Board board = new Board();
        ShipPlacer placer = new ShipPlacer();
        placer.placeShips(board);

        int shipCells = 0;
        for (int r = 0; r < GameConstants.BOARD_SIZE; r++) {
            for (int c = 0; c < GameConstants.BOARD_SIZE; c++) {
                if (board.getCell(r, c) == CellState.SHIP) {
                    shipCells++;
                }
            }
        }
        assertEquals(GameConstants.TOTAL_HITS_TO_WIN, shipCells);
    }
}