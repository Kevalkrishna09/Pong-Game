import java.awt.*;
import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame("Ping Pong Game");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        ScorePanel scorePanel = new ScorePanel();
        GamePanel gamePanel = new GamePanel(scorePanel);
        System.out.println("Started the game");
        window.add(scorePanel, BorderLayout.NORTH);
        window.add(gamePanel,BorderLayout.CENTER);
        window.pack();
        window.setLocationRelativeTo(null);//to have the window in center of the screen
        window.setVisible(true);
        gamePanel.startGame();

    }
}