package lnlearningsystem.ui;

import java.awt.*;
import javax.swing.*;
import lnlearningsystem.AppFrame;
import lnlearningsystem.model.Level;
import lnlearningsystem.model.QuizResult;

public class QuizPanel extends JPanel {
    AppFrame frame;
    JLabel infoLabel = new JLabel("Awaiting Quiz Start...");

    public QuizPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(20, 20));
        setBackground(new Color(245, 255, 245));

        infoLabel.setFont(new Font("Arial", Font.BOLD, 18));
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(infoLabel, BorderLayout.CENTER);

        JButton finishBtn = new JButton("Finish Quiz & Show Results (STUB)");
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.add(finishBtn);
        add(bottom, BorderLayout.SOUTH);

        finishBtn.addActionListener(e -> {
            // Simulate a result for testing the ResultsPanel
            QuizResult stubResult = new QuizResult(
                frame.currentUser.username, 
                "STUB_CATEGORY", 
                Level.BEGINNER, 
                10 // total questions
            );
            stubResult.correct = 7; // correct answers
            frame.showResults(stubResult);
        });
    }

    // Required method by AppFrame
    public void startQuiz(String category, Level level) {
        infoLabel.setText("<html><h2>Starting Quiz: " + category + " (" + level + ")</h2><p>Quiz content would load here.</p></html>");
    }
}