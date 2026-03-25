package battleship;

public final class GameConstants {
    private GameConstants() {}

    public static final int BOARD_SIZE = 10;
    public static final int[] SHIP_SIZES = {5, 4, 3, 3, 2};

    public static final int MAX_MISSES_IN_ROW = 5;
    public static final int MAX_STRIKES = 3;

    public static final int TOTAL_HITS_TO_WIN = 17; // 5+4+3+3+2
}