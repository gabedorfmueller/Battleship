package battleship;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class MessageDialogHelper {

    public static void showShipSunk(JFrame parent, int size) {
        JOptionPane.showMessageDialog(parent,
                "You sunk a ship of size " + size + "!",
                "Ship Sunk",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showWin(JFrame parent) {
        JOptionPane.showMessageDialog(parent,
                "You sank all the ships! You win!",
                "Victory",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showLoss(JFrame parent) {
        JOptionPane.showMessageDialog(parent,
                "You reached 3 strikes. You lose.",
                "Defeat",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static boolean confirmPlayAgain(JFrame parent) {
        int result = JOptionPane.showConfirmDialog(parent,
                "Play again?",
                "Play Again",
                JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION;
    }

    public static boolean confirmResetCurrentGame(JFrame parent) {
        int result = JOptionPane.showConfirmDialog(parent,
                "Are you sure you want to start a new game?",
                "Confirm",
                JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION;
    }

    public static boolean confirmQuit(JFrame parent) {
        int result = JOptionPane.showConfirmDialog(parent,
                "Quit the game?",
                "Quit",
                JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION;
    }
}