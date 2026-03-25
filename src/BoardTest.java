package battleship;

import org.junit.Test;
import static org.junit.Assert.*;

public class BoardTest {

    @Test
    public void testBoardResetSetsAllBlank() {
        Board board = new Board();
        for (int r = 0; r < GameConstants.BOARD_SIZE; r++) {
            for (int c = 0; c < GameConstants.BOARD_SIZE; c++) {
                assertEquals(CellState.BLANK, board.getCell(r, c));
            }
        }
    }
}