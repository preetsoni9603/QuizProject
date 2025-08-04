import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.List;

public class HomePage extends JFrame {
    private String username;

    public HomePage(String username) {
        this.username = username;
        setTitle("Home Page");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton quizBtn = new JButton("Start Quiz");
        JButton viewScoreBtn = new JButton("View Scores");

        quizBtn.addActionListener(e -> {
            new QuizFrame(username);
            this.dispose();
        });

        viewScoreBtn.addActionListener(e -> viewScores());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1));
        panel.add(quizBtn);
        panel.add(viewScoreBtn);

        add(panel);
        setVisible(true);
    }

    private void viewScores() {
        try {
            List<String> scores = DataManager.getScores(username);
            JOptionPane.showMessageDialog(this, String.join("\n", scores));
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}