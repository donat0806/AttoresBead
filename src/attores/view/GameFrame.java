package attores.view;

import attores.model.GameModel;
import attores.model.Player;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameFrame extends JFrame {
    private static final Color LIGHT = new Color(240, 217, 181);
    private static final Color DARK = new Color(181, 136, 99);
    private static final Color SELECTED = new Color(255, 230, 80);
    private static final Color TARGET = new Color(144, 220, 144);

    private GameModel model;
    private FieldButton[][] buttons;
    private final JPanel boardPanel = new JPanel();
    private final JLabel statusLabel = new JLabel();

    private int selRow = -1;
    private int selCol = -1;

    public GameFrame() {
        super("Áttörés");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        setJMenuBar(createMenuBar());

        setLayout(new BorderLayout());
        add(boardPanel, BorderLayout.CENTER);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setFont(statusLabel.getFont().deriveFont(16f));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        add(statusLabel, BorderLayout.SOUTH);

        newGame(8);
        setSize(700, 760);
        setMinimumSize(new Dimension(400, 450));
        setLocationRelativeTo(null);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu gameMenu = new JMenu("Játék");
        JMenu newGameMenu = new JMenu("Új játék");
        for (int size : new int[]{6, 8, 10}) {
            JMenuItem item = new JMenuItem(size + " × " + size);
            item.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    newGame(size);
                }
            });
            newGameMenu.add(item);
        }
        gameMenu.add(newGameMenu);
        gameMenu.addSeparator();
        JMenuItem exitItem = new JMenuItem("Kilépés");
        exitItem.addActionListener(e -> System.exit(0));
        gameMenu.add(exitItem);
        menuBar.add(gameMenu);
        return menuBar;
    }

    private void newGame(int size) {
        model = new GameModel(size);
        selRow = -1;
        selCol = -1;
        boardPanel.removeAll();
        boardPanel.setLayout(new GridLayout(size, size));
        buttons = new FieldButton[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                FieldButton b = new FieldButton();
                b.addActionListener(new FieldListener(r, c));
                buttons[r][c] = b;
                boardPanel.add(b);
            }
        }
        boardPanel.revalidate();
        refresh();
    }

    private class FieldListener implements ActionListener {
        private final int row;
        private final int col;

        FieldListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (model.getField(row, col) == model.getCurrentPlayer()) {
                selRow = row;
                selCol = col;
            } else if (selRow != -1 && model.move(selRow, selCol, row, col)) {
                selRow = -1;
                selCol = -1;
            }
            refresh();
            checkGameOver();
        }
    }

    private void refresh() {
        int size = model.getSize();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                FieldButton b = buttons[r][c];
                Color bg = (r + c) % 2 == 0 ? LIGHT : DARK;
                if (r == selRow && c == selCol) {
                    bg = SELECTED;
                } else if (selRow != -1 && model.isValidMove(selRow, selCol, r, c)) {
                    bg = TARGET;
                }
                b.setBackground(bg);
                b.setPiece(model.getField(r, c));
            }
        }
        statusLabel.setText("Soron következik: " + model.getCurrentPlayer().getName() + " játékos");
    }

    private void checkGameOver() {
        Player winner = model.getWinner();
        if (winner != null) {
            JOptionPane.showMessageDialog(this, winner.getName() + " játékos győzött!",
                    "Vége a játéknak", JOptionPane.INFORMATION_MESSAGE);
            newGame(model.getSize());
        }
    }
}
