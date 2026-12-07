package TicTacToe;

import java.util.ArrayList;
import static java.util.Collections.shuffle;
import java.util.List;

public class TicTacToeModel {
    public record Point(int r, int c) {}
    private final Player[][] board;
    private final int size;
    private Player currentPlayer;
    private int emptyFields;
    private final List<ModelListener> listeners;
    private List<Point> OPieces ;
    private List<Point> XPieces;
   
    
    public TicTacToeModel(int size){
        this.size = size;
        board = new Player[size][size];
        listeners = new ArrayList<>();
        currentPlayer = Player.X;
        emptyFields = size * size;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                board[r][c] = Player.NONE;
            }
        }
        OPieces = new ArrayList<>();
        XPieces = new ArrayList<>();
    }
    
    public void step(int r, int c){
        if (board[r][c] != Player.NONE) {
            return; 
        }
        
        board[r][c] = currentPlayer;
        if(currentPlayer == Player.O){
            OPieces.add(new Point(r,c));
        }
        else{
            XPieces.add(new Point(r,c));
        }
        emptyFields--;
        fireFieldChanged(r, c, currentPlayer);
        
        int maxLine = getMaxLineLength(r, c);
        
        if (maxLine >= 5) {
            fireGameOver(currentPlayer);
            return;
        } else if (maxLine == 4) {
            removeRandomPieces(currentPlayer, 2);
        } else if (maxLine == 3) {
            removeRandomPieces(currentPlayer, 1);
        }
        if (emptyFields == 0) {
            fireGameOver(Player.NONE);
            return;
        }
        
        currentPlayer = (currentPlayer == Player.X) ? Player.O : Player.X;
    }
    
    public Player getCurrentPlayer(){
        return currentPlayer;
    }
    public int getSize() {
        return size;
    }
    
    public Player getField(int r, int c){
        return board[r][c];
    }
    
    public void addModelListener(ModelListener listener){
        listeners.add(listener);
    }
    
    private int getMaxLineLength(int r, int c){
        int[][] directions = { {0, 1}, {1, 0}, {1, 1}, {-1, 1} };
        int maxLength = 0;
        for (int[] dir : directions) {
            int dr = dir[0];
            int dc = dir[1];
            
            int currentLength = 1 + countInDirection(r, c, dr, dc) + countInDirection(r, c, -dr, -dc);
            
            if (currentLength > maxLength) {
                maxLength = currentLength;
            }
        }
        return maxLength;
    }
    
    private int countInDirection(int r, int c, int dr, int dc) {
        int count = 0;
        int currR = r + dr;
        int currC = c + dc;
        while (currR >= 0 && currR < size && currC >= 0 && currC < size && board[currR][currC] == currentPlayer) {
            count++;
            currR += dr;
            currC += dc;
        }
        return count;
    }
    
    private void removeRandomPieces(Player player, int count){
        List<Point> playerPieces;
        if(player == Player.O){
            playerPieces = OPieces;
        }
        else{
            playerPieces = XPieces;
        }
        
        int actualCount = Math.min(count, playerPieces.size());
        if (actualCount == 0) return;
        
        shuffle(playerPieces);
        
        for (int i = 0; i < actualCount; i++) {
            Point p = playerPieces.removeFirst();
            board[p.r()][p.c()] = Player.NONE;
            emptyFields++;              
            fireFieldChanged(p.r(), p.c(), Player.NONE);
        }
    }
    private void fireFieldChanged(int r, int c, Player player) {
        for (ModelListener listener : listeners) {
            listener.fieldChanged(r, c, player);
        }
    }
    
    private void fireGameOver(Player winner) {
        for (ModelListener listener : listeners) {
            listener.gameOver(winner);
        }
    }
}
