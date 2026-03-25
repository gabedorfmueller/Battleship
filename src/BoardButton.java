package battleship;

import javax.swing.JButton;

public class BoardButton extends JButton {
    private final int row;
    private final int col;

    public BoardButton(int row, int col) {
        super("~"); // BLANK wave
        this.row = row;
        this.col = col;
        setFocusPainted(false);
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}