package battleship;

public class BattleShipGame {

    public static class ShotResult {
        public final boolean hit;
        public final boolean sunk;
        public final boolean win;
        public final boolean loss;
        public final int shipSize;

        public ShotResult(boolean hit, boolean sunk, boolean win, boolean loss, int shipSize) {
            this.hit = hit;
            this.sunk = sunk;
            this.win = win;
            this.loss = loss;
            this.shipSize = shipSize;
        }
    }

    private final Board board;
    private final ShipPlacer shipPlacer;

    private int missInRow;
    private int strikeCount;
    private int totalMiss;
    private int totalHit;
    private boolean gameOver;

    public BattleShipGame() {
        this.board = new Board();
        this.shipPlacer = new ShipPlacer();
        resetGame();
    }

    public void resetGame() {
        shipPlacer.placeShips(board);
        missInRow = 0;
        strikeCount = 0;
        totalMiss = 0;
        totalHit = 0;
        gameOver = false;
    }

    public ShotResult fireAt(int row, int col) {
        if (gameOver) {
            return new ShotResult(false, false, false, false, 0);
        }

        CellState current = board.getCell(row, col);
        if (current == CellState.HIT || current == CellState.MISS) {
            // already fired here; no effect
            return new ShotResult(false, false, false, false, 0);
        }

        boolean hit = false;
        boolean sunk = false;
        boolean win = false;
        boolean loss = false;
        int shipSize = 0;

        if (board.hasShipAt(row, col)) {
            hit = true;
            totalHit++;
            missInRow = 0;
            board.setCell(row, col, CellState.HIT);

            Ship ship = board.getShipAt(row, col);
            if (ship != null) {
                ship.registerHit(new Coordinate(row, col));
                if (ship.isSunk()) {
                    sunk = true;
                    shipSize = ship.getSize();
                }
            }

            if (totalHit >= GameConstants.TOTAL_HITS_TO_WIN) {
                win = true;
                gameOver = true;
            }
        } else {
            hit = false;
            totalMiss++;
            missInRow++;
            board.setCell(row, col, CellState.MISS);

            if (missInRow >= GameConstants.MAX_MISSES_IN_ROW) {
                strikeCount++;
                missInRow = 0;
            }

            if (strikeCount >= GameConstants.MAX_STRIKES) {
                loss = true;
                gameOver = true;
            }
        }

        return new ShotResult(hit, sunk, win, loss, shipSize);
    }

    public Board getBoard() {
        return board;
    }

    public int getMissInRow() {
        return missInRow;
    }

    public int getStrikeCount() {
        return strikeCount;
    }

    public int getTotalMiss() {
        return totalMiss;
    }

    public int getTotalHit() {
        return totalHit;
    }

    public boolean isGameOver() {
        return gameOver;
    }
}