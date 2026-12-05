package attores.model;

public class GameModel {
    private final int size;
    private final Player[][] board;
    private Player currentPlayer;

    public GameModel(int size) {
        this.size = size;
        board = new Player[size][size];
        for (int c = 0; c < size; c++) {
            board[0][c] = Player.BLACK;
            board[1][c] = Player.BLACK;
            board[size - 2][c] = Player.WHITE;
            board[size - 1][c] = Player.WHITE;
        }
        currentPlayer = Player.WHITE;
    }

    public int getSize() { return size; }

    public Player getField(int row, int col) { return board[row][col]; }

    public Player getCurrentPlayer() { return currentPlayer; }

    public boolean isValidMove(int fr, int fc, int tr, int tc) {
        if (tr < 0 || tr >= size || tc < 0 || tc >= size) return false;
        if (board[fr][fc] != currentPlayer) return false;
        if (tr - fr != currentPlayer.getDirection()) return false;
        int dc = tc - fc;
        if (dc == 0) {
            return board[tr][tc] == null;
        }
        if (Math.abs(dc) == 1) {
            return board[tr][tc] != currentPlayer;
        }
        return false;
    }

    public boolean move(int fr, int fc, int tr, int tc) {
        if (!isValidMove(fr, fc, tr, tc)) return false;
        board[tr][tc] = currentPlayer;
        board[fr][fc] = null;
        currentPlayer = currentPlayer.opponent();
        return true;
    }

    public Player getWinner() {
        for (int c = 0; c < size; c++) {
            if (board[0][c] == Player.WHITE) return Player.WHITE;
            if (board[size - 1][c] == Player.BLACK) return Player.BLACK;
        }
        if (!hasAnyMove()) return currentPlayer.opponent();
        return null;
    }

    private boolean hasAnyMove() {
        int d = currentPlayer.getDirection();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                for (int dc = -1; dc <= 1; dc++) {
                    if (isValidMove(r, c, r + d, c + dc)) return true;
                }
            }
        }
        return false;
    }
}
