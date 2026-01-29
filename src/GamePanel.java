import java.awt.*;
import javax.swing.*;

public class GamePanel extends JPanel implements Runnable {


    final int originalTileSize = 16;
    final int scale = 3;
    final int tileSize = originalTileSize*scale;
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    final int screenWidth = tileSize * maxScreenCol; // 768 pixels
    final int screenHeight = tileSize * maxScreenRow; // 576 pixels
    final int FPS = 60;
    KeyHandler keyHandler=new KeyHandler();
    GameState gameState = GameState.RUNNING;


    //Rectangle
    int RECT_X = 329;
    int RECT_Y= 530;
    CustomRectangle rectangle= new CustomRectangle(RECT_X,RECT_Y,keyHandler,screenWidth,screenHeight);
    Circle circle = new Circle(screenHeight,screenWidth ,rectangle,gameState);

    //Score label
    ScorePanel scorePanel ;
    public GamePanel(ScorePanel scorePanel){
        this.setPreferredSize(new Dimension(screenWidth,screenHeight));
        this.setBackground(Color.BLACK);

        this.setFocusable(true);
        this.addKeyListener(keyHandler);
        this.scorePanel = scorePanel;


    }

    Thread gameThread ;
    public void startGame(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

        double drawInterval = (double) 1000_000_000 /FPS; // 60 FPS , one billion nanoseconds in one second
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        while(gameThread != null){

            currentTime= System.nanoTime();
            delta += (currentTime-lastTime)/drawInterval;
            lastTime= currentTime;
            while(delta>=1){
                update();
                repaint();
                delta--;
            }


        }
    }

    private void update() {
        GameState gameStateAfterCircleUpdate = circle.update(scorePanel);
        if(gameStateAfterCircleUpdate==GameState.GAME_OVER)gameOver();
        rectangle.update();
    }
    private void gameOver(){
        System.out.println("inside game over");

        String message = "Game Over! \n Your Score: "+scorePanel.getScore();

        JOptionPane.showMessageDialog(
                        this,
                        message,
                        "Game Over",
                        JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        try{
            circle.draw(g2);

            rectangle.draw(g2);
        }finally {
            g2.dispose();
        }
    }
}
