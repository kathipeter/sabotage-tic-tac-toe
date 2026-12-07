package TicTacToe;

public interface ModelListener {
    void fieldChanged(int r, int c, Player player);
    void gameOver(Player winner);
    void turnChanged(Player nextPlayer);
}
