package attores;

import attores.view.GameFrame;

import javax.swing.SwingUtilities;

public class Main {
    public static void main() {
        SwingUtilities.invokeLater(() -> new GameFrame().setVisible(true));
    }
}
