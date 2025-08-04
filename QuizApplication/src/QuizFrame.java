import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.*;

public class QuizFrame extends JFrame {
    private List<Question> questions;
    private int index = 0, score = 0;
    private String username;
    private JLabel questionLabel;
    private JRadioButton[] options;
    private ButtonGroup bg;
    private JButton nextButton;

    public QuizFrame(String username) {
        this.username = username;
        questions = QuestionBank.getQuestions();
        setTitle("Quiz");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        questionLabel = new JLabel();
        options = new JRadioButton[4];
        bg = new ButtonGroup();

        JPanel panel = new JPanel(new GridLayout(6, 1));
        panel.add(questionLabel);
        for (int i = 0; i < 4; i++) {
            options[i] = new JRadioButton();
            bg.add(options[i]);
            panel.add(options[i]);
        }

        nextButton = new JButton("Next");
        nextButton.addActionListener(e -> checkAndNext());
        panel.add(nextButton);

        add(panel);
        loadQuestion();
        setVisible(true);
    }

    private void loadQuestion() {
        if (index < questions.size()) {
            Question q = questions.get(index);
            questionLabel.setText((index + 1) + ". " + q.question);
            for (int i = 0; i < 4; i++) {
                options[i].setText(q.options[i]);
            }
            bg.clearSelection();
        } else {
            showScore();
        }
    }

    private void checkAndNext() {
        if (bg.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "Please select an answer");
            return;
        }
        int selected = -1;
        for (int i = 0; i < 4; i++) {
            if (options[i].isSelected()) {
                selected = i;
                break;
            }
        }
        if (selected == questions.get(index).correctOption) score++;
        index++;
        loadQuestion();
    }

    private void showScore() {
        try {
            DataManager.saveScore(username, score);
        } catch (IOException e) {
            e.printStackTrace();
        }
        JOptionPane.showMessageDialog(this, "Quiz Finished! Your score: " + score);
        new HomePage(username);
        this.dispose();
    }
}
