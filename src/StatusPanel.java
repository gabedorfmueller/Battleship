package battleship;

import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.GridLayout;

public class StatusPanel extends JPanel {
    private final JLabel missLabel;
    private final JLabel strikeLabel;
    private final JLabel totalMissLabel;
    private final JLabel totalHitLabel;

    public StatusPanel() {
        setLayout(new GridLayout(2, 2));

        missLabel = new JLabel("Misses in a row: 0");
        strikeLabel = new JLabel("Strikes: 0");
        totalMissLabel = new JLabel("Total Misses: 0");
        totalHitLabel = new JLabel("Total Hits: 0");

        add(missLabel);
        add(strikeLabel);
        add(totalMissLabel);
        add(totalHitLabel);
    }

    public void updateFromGame(BattleShipGame game) {
        missLabel.setText("Misses in a row: " + game.getMissInRow());
        strikeLabel.setText("Strikes: " + game.getStrikeCount());
        totalMissLabel.setText("Total Misses: " + game.getTotalMiss());
        totalHitLabel.setText("Total Hits: " + game.getTotalHit());
    }
}