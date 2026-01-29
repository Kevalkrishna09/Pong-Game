import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.util.Random;
import javax.swing.*;

public class Circle  {
    Random random;
    int CIRCLE_X ;
    int CIRCLE_Y ;
    int CIRCLE_R = 20;
    double CIRCLE_VX = 5;
    double CIRCLE_VY = 5;
    int screenHeight,screenWidth;
    GameState gameState;
    CustomRectangle rectangle;
    Circle(int screenHeight,int screenWidth,CustomRectangle rectangle,GameState gameState){
        this.screenWidth=screenWidth;
        this.screenHeight=screenHeight;
        this.rectangle= rectangle;
        random = new Random();
        this.gameState= gameState;
        init();
    }
    private void init(){
        CIRCLE_X = random.nextInt((screenWidth) + 1);
        CIRCLE_Y = random.nextInt(0,(screenHeight/2));
    }

    Shape shape(){
        return new Ellipse2D.Double(CIRCLE_X - CIRCLE_R, CIRCLE_Y - CIRCLE_R, 2*CIRCLE_R, 2*CIRCLE_R);
    }
    public GameState update(ScorePanel scorePanel){
        CIRCLE_X += CIRCLE_VX;
        CIRCLE_Y += CIRCLE_VY;

        if(CIRCLE_X+CIRCLE_R>=screenWidth || CIRCLE_X-CIRCLE_R<=0){
            CIRCLE_VX = -CIRCLE_VX;
        }
        if( CIRCLE_Y-CIRCLE_R<=0){
            CIRCLE_VY = -CIRCLE_VY;
        }
        if(CIRCLE_Y+CIRCLE_R>=screenHeight){
            //game over
            System.out.println("touched the bottom");
            CIRCLE_VY = -CIRCLE_VY;
            gameState = GameState.GAME_OVER;
            return gameState;

        }
        //if it collides with rectangle

        int closestX = clamp(CIRCLE_X,rectangle.RECT_X,rectangle.RECT_X+rectangle.RECT_WIDTH);
        int closestY = clamp(CIRCLE_Y,rectangle.RECT_Y,rectangle.RECT_Y+rectangle.RECT_HEIGHT);

        //now we determine the distance between closest point on rect and center of circle
        int dx = CIRCLE_X-closestX;
        int dy = CIRCLE_Y- closestY;
        if(collide(dx,dy,CIRCLE_R)){
            int currentScore = scorePanel.getScore();
            scorePanel.setScore(currentScore+1);
            scorePanel.setCurrentScore();

            CIRCLE_VY = -CIRCLE_VY;
            double addX = CIRCLE_VX <0 ? -0.5: .5;
            CIRCLE_VX += addX;
            double addY = CIRCLE_VY<0? -0.5: 0.5;
            CIRCLE_VY += addY;
        }
        return gameState;

    }
    private int clamp(int value,int min , int max){
        if(value<min)return min;
        if(value>max)return max;
        return value;
    }
    private boolean collide(int dx,int dy,int radius){
        return (dx*dx+ dy*dy) <= (radius*radius);
    }
    public void draw(Graphics2D g2){
        g2.setPaint(Color.GRAY);
        g2.fill(shape());
    }
}
