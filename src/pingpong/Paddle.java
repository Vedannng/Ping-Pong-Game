package pingpong;

import java.awt.*;

public class Paddle {
    private int x, y;
    private int width, height;
    private int speed = 10;
    private int score = 0;
    private Color color; 
    public Paddle(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
    }

    public void moveUp() {
        if (y - speed >= 0) y -= speed;
    }

    public void moveDown(int windowHeight) {
        if (y + height + speed <= windowHeight) y += speed;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void incrementScore() { score++; }
    public int getScore() { return score; }

    public int getX() { return x; }
    public int getY() { return y; }
}
