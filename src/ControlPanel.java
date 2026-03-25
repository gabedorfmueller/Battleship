package battleship;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.FlowLayout;

public class ControlPanel extends JPanel {
    private final JButton playAgainButton;
    private final JButton quitButton;

    public ControlPanel(BattleShipFrame frame) {
        setLayout(new FlowLayout());

        playAgainButton = new JButton("Play Again");
        quitButton = new JButton("Quit");

        playAgainButton.addActionListener(e -> frame.handlePlayAgain());
        quitButton.addActionListener(e -> frame.handleQuit());

        add(playAgainButton);
        add(quitButton);
    }
}