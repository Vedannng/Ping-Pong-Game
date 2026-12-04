package pingpong;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class GameWindow extends JFrame {
    public GameWindow() {
        setTitle("Ping Pong");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        
        String[] options = {"Single Player", "Two Players"};
        int choice = JOptionPane.showOptionDialog(
                null,
                "Choose Game Mode:",
                "Ping Pong",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        boolean singlePlayer = (choice == 0);

        if (singlePlayer) {
            
            String[] levels = {"Easy", "Medium", "Hard"};
            int difficultyChoice = JOptionPane.showOptionDialog(
                    null,
                    "Select Difficulty:",
                    "AI Difficulty",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    levels,
                    levels[1]
            );
            add(new GamePanel(true, difficultyChoice));
        } else {
            
            String[] pointOptions = {"21 Points", "Endless"};
            int pointLimitChoice = JOptionPane.showOptionDialog(
                    null,
                    "Choose game mode:",
                    "Two Player Mode",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    pointOptions,
                    pointOptions[0]
            );
            boolean usePointLimit = (pointLimitChoice == 0);

            add(new GamePanel(false, usePointLimit));
        }

        pack();
    }

    public static void main(String[] args) {
        GameWindow window = new GameWindow();
        window.setVisible(true);
    }
}
