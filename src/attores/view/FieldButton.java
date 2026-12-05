package attores.view;

import attores.model.Player;

import javax.swing.*;
import java.awt.*;

public class FieldButton extends JButton {
    private Player piece;

    public FieldButton() {
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(true);
    }

    public void setPiece(Player piece) {
        this.piece = piece;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fillRect(0, 0, getWidth(), getHeight());

        if (piece != null) {
            int d = (int) (Math.min(getWidth(), getHeight()) * 0.75);
            int x = (getWidth() - d) / 2;
            int y = (getHeight() - d) / 2;
            g2.setColor(piece == Player.WHITE ? Color.WHITE : Color.BLACK);
            g2.fillOval(x, y, d, d);
            g2.setColor(Color.DARK_GRAY);
            g2.setStroke(new BasicStroke(2));
            g2.drawOval(x, y, d, d);
        }
    }
}
