package battleship;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BoardButtonListener implements ActionListener {

    private final BattleShipGame game;
    private final BattleShipFrame frame;

    public BoardButtonListener(BattleShipGame game, BattleShipFrame frame) {
        this.game = game;
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!(e.getSource() instanceof BoardButton)) {
            return;
        }

        BoardButton button = (BoardButton) e.getSource();
        int row = button.getRow();
        int col = button.getCol();

        BattleShipGame.ShotResult result = game.fireAt(row, col);

        if (result.hit) {
            button.setText("X");
            button.setForeground(Color.RED);
        } else {
            button.setText("M");
            button.setForeground(Color.ORANGE);
        }
        button.setEnabled(false);

        frame.updateStatusPanel();

        if (result.sunk) {
            MessageDialogHelper.showShipSunk(frame, result.shipSize);
        }

        if (result.win) {
            MessageDialogHelper.showWin(frame);
            if (MessageDialogHelper.confirmPlayAgain(frame)) {
                frame.resetGame();
            }
        } else if (result.loss) {
            MessageDialogHelper.showLoss(frame);
            if (MessageDialogHelper.confirmPlayAgain(frame)) {
                frame.resetGame();
            }
        }
    }
}