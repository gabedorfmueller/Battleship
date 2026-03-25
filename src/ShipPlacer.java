package battleship;

import java.util.ArrayList;
import java.util.List;

public class ShipPlacer {
    private final RandomNumberGenerator rng = new RandomNumberGenerator();

    public void placeShips(Board board) {
        board.reset();
        for (int size : GameConstants.SHIP_SIZES) {
            placeSingleShip(board, size);
        }
    }

    private void placeSingleShip(Board board, int size) {
        boolean placed = false;
        while (!placed) {
            boolean horizontal = rng.nextBoolean();
            if (horizontal) {
                int row = rng.nextInt(GameConstants.BOARD_SIZE);
                List<Integer> starts = findStartsInRow(board, row, size);
                if (!starts.isEmpty()) {
                    int startIndex = starts.get(rng.nextInt(starts.size()));
                    Ship ship = new Ship(size);
                    for (int c = startIndex; c < startIndex + size; c++) {
                        ship.addCoordinate(new Coordinate(row, c));
                    }
                    board.addShip(ship);
                    placed = true;
                }
            } else {
                int col = rng.nextInt(GameConstants.BOARD_SIZE);
                List<Integer> starts = findStartsInColumn(board, col, size);
                if (!starts.isEmpty()) {
                    int startIndex = starts.get(rng.nextInt(starts.size()));
                    Ship ship = new Ship(size);
                    for (int r = startIndex; r < startIndex + size; r++) {
                        ship.addCoordinate(new Coordinate(r, col));
                    }
                    board.addShip(ship);
                    placed = true;
                }
            }
        }
    }

    private List<Integer> findStartsInRow(Board board, int row, int size) {
        List<Integer> starts = new ArrayList<>();
        int count = 0;
        for (int c = 0; c < GameConstants.BOARD_SIZE; c++) {
            if (board.getCell(row, c) == CellState.BLANK) {
                count++;
            } else {
                count = 0;
            }
            if (count >= size) {
                starts.add(c - size + 1);
            }
        }
        return starts;
    }

    private List<Integer> findStartsInColumn(Board board, int col, int size) {
        List<Integer> starts = new ArrayList<>();
        int count = 0;
        for (int r = 0; r < GameConstants.BOARD_SIZE; r++) {
            if (board.getCell(r, col) == CellState.BLANK) {
                count++;
            } else {
                count = 0;
            }
            if (count >= size) {
                starts.add(r - size + 1);
            }
        }
        return starts;
    }
}