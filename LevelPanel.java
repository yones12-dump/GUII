package lnlearningsystem.ui;

import java.awt.*;
import javax.swing.*;
import lnlearningsystem.AppFrame;
import lnlearningsystem.model.Level;

public class LevelPanel extends JPanel {
    AppFrame frame;
    String category;
    JComboBox<String> levelCombo = new JComboBox<>(new String[] {"Beginner", "Intermediate", "Advanced"});
    JButton startBtn = new JButton("Start Quiz");
    JButton backBtn = new JButton("Back");

    public LevelPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new GridBagLayout());
        setBackground(new Color(255, 230, 230));
        levelCombo.setFont(new Font("Arial", Font.PLAIN, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);

        c.gridx = 0; c.gridy = 0;
        add(new JLabel("<html><h2>Select Level</h2></html>"), c);
        c.gridy++;
        add(levelCombo, c);
        c.gridy++;
        add(startBtn, c);
        c.gridx = 1;
        add(backBtn, c);

        startBtn.addActionListener(e -> {
            String s = (String) levelCombo.getSelectedItem();
            Level lvl;
            if ("Intermediate".equals(s)) lvl = Level.INTERMEDIATE;
            else if ("Advanced".equals(s)) lvl = Level.ADVANCED;
            else lvl = Level.BEGINNER;
            frame.startQuiz(category, lvl);
        });

        backBtn.addActionListener(e -> frame.showCategory());
    }

    public void setCategory(String category) {
        this.category = category;
    }
}