package battleship;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private final CellState[][] grid;
    private final List<Ship> ships = new ArrayList<>();

    public Board() {
        grid = new CellState[GameConstants.BOARD_SIZE][GameConstants.BOARD_SIZE];
        reset();
    }

    public void reset() {
        for (int r = 0; r < GameConstants.BOARD_SIZE; r++) {
            for (int c = 0; c < GameConstants.BOARD_SIZE; c++) {
                grid[r][c] = CellState.BLANK;
            }
        }
        ships.clear();
    }

    public CellState getCell(int row, int col) {
        return grid[row][col];
    }

    public void setCell(int row, int col, CellState state) {
        grid[row][col] = state;
    }

    public void addShip(Ship ship) {
        ships.add(ship);
        for (Coordinate c : ship.getCoordinates()) {
            grid[c.getRow()][c.getCol()] = CellState.SHIP;
        }
    }

    public boolean hasShipAt(int row, int col) {
        return grid[row][col] == CellState.SHIP;
    }

    public Ship getShipAt(int row, int col) {
        Coordinate target = new Coordinate(row, col);
        for (Ship s : ships) {
            if (s.occupies(target)) {
                return s;
            }
        }
        return null;
    }

    public List<Ship> getShips() {
        return ships;
    }
}