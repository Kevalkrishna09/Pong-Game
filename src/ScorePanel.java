import java.awt.*;
import javax.swing.*;

public class ScorePanel extends JPanel {
    private final JLabel scoreLabel;

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    private int score = 0;
    public ScorePanel() {
        setPreferredSize(new Dimension(768, 50));
        setBackground(Color.GRAY);
        setLayout(new BorderLayout());

        scoreLabel = new JLabel("0");
        scoreLabel.setFont(new Font("MONOSPACED", Font.BOLD, 30));
        scoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        scoreLabel.setForeground(Color.WHITE);
        add(scoreLabel, BorderLayout.CENTER);
    }

    public void setCurrentScore() {
        // This method will be explained later in chapter 7
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                scoreLabel.setText(Integer.toString(score));
            }
        });
    }
}
