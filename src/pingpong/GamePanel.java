package pingpong;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class GamePanel extends JPanel implements ActionListener {
    private Paddle player1, player2;
    private Ball ball;
    private Timer timer;
    private final int WIDTH = 800;
    private final int HEIGHT = 600;
    private boolean singlePlayer;

    // AI variables
    private int aiSpeed = 6;
    private int aiErrorMargin = 20;
    private int aiDelay = 3;  
    private int aiDelayCounter = 0;

    // Track key states
    private boolean wPressed = false;
    private boolean sPressed = false;
    private boolean upPressed = false;
    private boolean downPressed = false;

    // Background image
    private BufferedImage backgroundImage;


    private final int WINNING_SCORE = 21;
    private boolean usePointLimit = false; 

    public GamePanel(boolean singlePlayer) {
        this.singlePlayer = singlePlayer;
        initGamePanel();
    }

    public GamePanel(boolean singlePlayer, int difficulty) {
        this(singlePlayer);
        switch (difficulty) {
            case 0: // Easy
                aiSpeed = 5;
                aiErrorMargin = 80;
                aiDelay = 5;
                break;
            case 1: // Medium
                aiSpeed = 7;
                aiErrorMargin = 30;
                aiDelay = 3;
                break;
            case 2: // Hard
                aiSpeed = 10;
                aiErrorMargin = 5;
                aiDelay = 1;
                break;
        }
    }

    
    public GamePanel(boolean singlePlayer, boolean usePointLimit) {
        this(singlePlayer);
        this.usePointLimit = usePointLimit;
    }

    private void initGamePanel() {
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        
        try {
            backgroundImage = ImageIO.read(getClass().getResource("images/background.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        
        player1 = new Paddle(50, HEIGHT / 2 - 50, 15, 100, Color.BLUE);
        player2 = new Paddle(WIDTH - 65, HEIGHT / 2 - 50, 15, 100, Color.RED);

        
        ball = new Ball(WIDTH / 2 - 10, HEIGHT / 2 - 10, 20, 20);

        timer = new Timer(15, this);
        timer.start();

        setFocusable(true);
        setupKeyBindings();
    }

    private void setupKeyBindings() {
        InputMap im = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getActionMap();

        // Player 1 controls
        im.put(KeyStroke.getKeyStroke("W"), "p1UpPressed");
        im.put(KeyStroke.getKeyStroke("released W"), "p1UpReleased");
        im.put(KeyStroke.getKeyStroke("S"), "p1DownPressed");
        im.put(KeyStroke.getKeyStroke("released S"), "p1DownReleased");

        am.put("p1UpPressed", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { wPressed = true; }
        });
        am.put("p1UpReleased", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { wPressed = false; }
        });
        am.put("p1DownPressed", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { sPressed = true; }
        });
        am.put("p1DownReleased", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { sPressed = false; }
        });

        // Player 2 controls
        im.put(KeyStroke.getKeyStroke("UP"), "p2UpPressed");
        im.put(KeyStroke.getKeyStroke("released UP"), "p2UpReleased");
        im.put(KeyStroke.getKeyStroke("DOWN"), "p2DownPressed");
        im.put(KeyStroke.getKeyStroke("released DOWN"), "p2DownReleased");

        am.put("p2UpPressed", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { upPressed = true; }
        });
        am.put("p2UpReleased", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { upPressed = false; }
        });
        am.put("p2DownPressed", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { downPressed = true; }
        });
        am.put("p2DownReleased", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { downPressed = false; }
        });
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);
        }

        
        player1.draw(g);
        player2.draw(g);
        ball.draw(g);

       
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        String scoreText = player1.getScore() + " : " + player2.getScore();
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(scoreText);
        g.drawString(scoreText, (WIDTH - textWidth) / 2, 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       
        if (wPressed) player1.moveUp();
        if (sPressed) player1.moveDown(HEIGHT);

        
        if (singlePlayer) {
            aiMove();
        } else {
            if (upPressed) player2.moveUp();
            if (downPressed) player2.moveDown(HEIGHT);
        }

        
        ball.move();
        ball.checkCollision(player1, player2, WIDTH, HEIGHT);

       
        if (!singlePlayer && usePointLimit) {
            if (player1.getScore() >= WINNING_SCORE || player2.getScore() >= WINNING_SCORE) {
                String winner = player1.getScore() >= WINNING_SCORE ? "Player 1 Wins!" : "Player 2 Wins!";
                JOptionPane.showMessageDialog(this, winner, "Game Over", JOptionPane.INFORMATION_MESSAGE);

               
                player1 = new Paddle(50, HEIGHT / 2 - 50, 15, 100, Color.BLUE);
                player2 = new Paddle(WIDTH - 65, HEIGHT / 2 - 50, 15, 100, Color.RED);
                ball = new Ball(WIDTH / 2 - 10, HEIGHT / 2 - 10, 20, 20);
            }
        }

        repaint();
    }

    private void aiMove() {
        aiDelayCounter++;
        if (aiDelayCounter % aiDelay != 0) return;

        double ballCenterY = ball.getBounds().getCenterY();
        double paddleCenterY = player2.getY() + player2.getBounds().getHeight() / 2.0;
        double predictedY = ballCenterY + (ballCenterY - paddleCenterY) * 0.15;
        int targetY = (int)(predictedY + (Math.random() * aiErrorMargin - aiErrorMargin / 2));

        if (targetY < paddleCenterY - aiSpeed) {
            player2.moveUp();
        } else if (targetY > paddleCenterY + aiSpeed) {
            player2.moveDown(HEIGHT);
        }
    }
}
