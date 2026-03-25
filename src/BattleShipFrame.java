package battleship;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class BattleShipFrame extends JFrame {

    private final BattleShipGame game;
    private final BoardButton[][] buttons;
    private final StatusPanel statusPanel;
    private final ControlPanel controlPanel;

    public BattleShipFrame() {
        super("Battleship - Single Player");
        this.game = new BattleShipGame();
        this.buttons = new BoardButton[GameConstants.BOARD_SIZE][GameConstants.BOARD_SIZE];

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(GameConstants.BOARD_SIZE, GameConstants.BOARD_SIZE));
        BoardButtonListener listener = new BoardButtonListener(game, this);

        for (int r = 0; r < GameConstants.BOARD_SIZE; r++) {
            for (int c = 0; c < GameConstants.BOARD_SIZE; c++) {
                BoardButton btn = new BoardButton(r, c);
                btn.addActionListener(listener);
                buttons[r][c] = btn;
                boardPanel.add(btn);
            }
        }

        statusPanel = new StatusPanel();
        controlPanel = new ControlPanel(this);

        add(boardPanel, BorderLayout.CENTER);
        add(statusPanel, BorderLayout.NORTH);
        add(controlPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    public void resetGame() {
        game.resetGame();
        for (int r = 0; r < GameConstants.BOARD_SIZE; r++) {
            for (int c = 0; c < GameConstants.BOARD_SIZE; c++) {
                BoardButton btn = buttons[r][c];
                btn.setText("~");
                btn.setEnabled(true);
                btn.setForeground(null);
            }
        }
        updateStatusPanel();
    }

    public void updateStatusPanel() {
        statusPanel.updateFromGame(game);
    }

    public void handlePlayAgain() {
        if (MessageDialogHelper.confirmResetCurrentGame(this)) {
            resetGame();
        }
    }

    public void handleQuit() {
        if (MessageDialogHelper.confirmQuit(this)) {
            System.exit(0);
        }
    }
}