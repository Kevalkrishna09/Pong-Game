import java.awt.*;
import java.security.Key;

public class CustomRectangle {
    int RECT_X;
    int RECT_Y;
    int screenWidth;
    int screenHeight;
    final int RECT_WIDTH = 190;
    final int RECT_HEIGHT = 30;
    final int RECT_SPEED  = 9;
    KeyHandler keyHandler ;

    public CustomRectangle(int RECT_X, int RECT_Y,KeyHandler keyHandler,int screenWidth,int screenHeight) {
        this.RECT_X = RECT_X;
        this.RECT_Y = RECT_Y;
        this.keyHandler= keyHandler;
        this.screenHeight=screenHeight;
        this.screenWidth=screenWidth;
    }
    public void update(){
        if(keyHandler.leftPressed){
            RECT_X-=RECT_SPEED;
            if(RECT_X<=0){
                RECT_X= 0;
            }

        }
        if(keyHandler.rightPressed){
            RECT_X+=RECT_SPEED;

            if(RECT_X>=(screenWidth-RECT_WIDTH)){
                RECT_X = screenWidth-RECT_WIDTH;
            }
        }
    }

    public void draw(Graphics2D g2){
        g2.setPaint(Color.GRAY);
        g2.fill(new Rectangle(RECT_X,RECT_Y,RECT_WIDTH,RECT_HEIGHT));
    }
}
