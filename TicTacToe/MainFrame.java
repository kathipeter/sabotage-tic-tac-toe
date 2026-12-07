package TicTacToe;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import static javax.swing.SwingUtilities.invokeLater;


public class MainFrame extends JFrame implements ModelListener{
    private TicTacToeModel model;
    private final JPanel boardPanel;
    private final JLabel statusLabel;
    private JButton[][] buttons;
    
    public MainFrame(){
        setTitle("Sabotage Tic-Tac-Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        //menu
        JMenuBar menuBar = new JMenuBar();
        JMenu gameMenu = new JMenu("Play");
        
        JMenuItem newGame6 = new JMenuItem("Play (6x6)");
        newGame6.addActionListener(e -> startNewGame(6));
        
        JMenuItem newGame10 = new JMenuItem("Play (10x10)");
        newGame10.addActionListener(e -> startNewGame(10));
        
        JMenuItem newGame14 = new JMenuItem("Play (14x14)");
        newGame14.addActionListener(e -> startNewGame(14));
        
        gameMenu.add(newGame6);
        gameMenu.add(newGame10);
        gameMenu.add(newGame14);
        menuBar.add(gameMenu);
        setJMenuBar(menuBar);
        
        //panel, status label
        boardPanel = new JPanel();
        add(boardPanel, BorderLayout.CENTER);
        
        statusLabel = new JLabel("Choose a game from the menu!");
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10,0,10,0));
        add(statusLabel, BorderLayout.SOUTH);
        
        //window
        setSize(800,800);
        setLocationRelativeTo(null);
        setVisible(true);
        
        startNewGame(6);
    }
    
    private void startNewGame(int size){
        model = new TicTacToeModel(size);
        model.addModelListener(this);
        
        boardPanel.removeAll();
        boardPanel.setLayout(new GridLayout(size, size));
        buttons = new JButton[size][size];
        
        for(int r = 0; r < size; r++){
            for(int c = 0; c < size; c++){
                JButton btn = new JButton("");
                btn.setFont(new Font("Arial", Font.BOLD, 20));
                btn.setFocusPainted(false);
                final int row = r;
                final int col = c;
                
                btn.addActionListener(e -> {
                    model.step(row, col);
                    turnChanged(model.getCurrentPlayer());
                });
                
                buttons[r][c] = btn;
                boardPanel.add(btn);
            }
        }
        
        turnChanged(Player.X);
        
        boardPanel.revalidate();
        boardPanel.repaint();
    }
    
    @Override
    public void fieldChanged(int r, int c, Player player) {
        JButton btn = buttons[r][c];
        if (null == player) {
            btn.setText("");
        } else switch (player) {
            case X -> {
                btn.setText("X");
                btn.setForeground(Color.BLUE);
            }
            case O -> {
                btn.setText("O");
                btn.setForeground(Color.RED);
            }
            default -> btn.setText("");
        }
    }

    @Override
    public void gameOver(Player winner) {
        String message = (winner == Player.NONE) ? "Tie!" : "Winner: " + winner;
        JOptionPane.showMessageDialog(this, message, "Game over", JOptionPane.INFORMATION_MESSAGE);
        startNewGame(model.getSize());
    }
    
    public void turnChanged(Player nextPlayer){
        statusLabel.setText(nextPlayer + " is next...");
    }
    
    public static void main(String[] args){
        invokeLater(MainFrame::new);
    }
    
}
