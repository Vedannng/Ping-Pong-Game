package pingpong;

import java.awt.*;

public class Ball {
    private int x, y;
    private int width, height;
    private int xVelocity = 5;
    private int yVelocity = 5;

    public Ball(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void draw(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillOval(x, y, width, height);
    }

    public void move() {
        x += xVelocity;
        y += yVelocity;
    }

    public void checkCollision(Paddle p1, Paddle p2, int windowWidth, int windowHeight) {
        
        if (y <= 0 || y + height >= windowHeight) {
            yVelocity = -yVelocity;
        }

        
        if (getBounds().intersects(p1.getBounds()) || getBounds().intersects(p2.getBounds())) {
            xVelocity = -xVelocity;
        }

        
        if (x <= 0) {
            x = windowWidth / 2 - width / 2;
            y = windowHeight / 2 - height / 2;
            xVelocity = -xVelocity;
            p2.incrementScore(); 
        }

        
        if (x + width >= windowWidth) {
            x = windowWidth / 2 - width / 2;
            y = windowHeight / 2 - height / 2;
            xVelocity = -xVelocity;
            p1.incrementScore(); 
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}
