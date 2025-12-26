package lnlearningsystem.ui;

import java.awt.*;   // So it knows what 'parent' is
import java.util.*; // So it knows what 'User' is
import java.util.stream.Collectors;    // To be safe, import all models
import javax.swing.*;
import lnlearningsystem.AppFrame;
import lnlearningsystem.DataStore;
import lnlearningsystem.model.*;

public class ProfilePanel extends JPanel {
     AppFrame frame;
    JTextArea area = new JTextArea();

    public ProfilePanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());
        setBackground(new Color(230, 245, 255));
        area.setFont(new Font("Consolas", Font.PLAIN, 14));
        add(new JLabel("<html><h2>Profile & Progress</h2></html>"), BorderLayout.NORTH);
        area.setEditable(false);
        add(new JScrollPane(area), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton back = new JButton("Back");
        bottom.add(back);
        add(bottom, BorderLayout.SOUTH);
        back.addActionListener(e -> frame.showMenu());
    }

    public void refresh() {
        DataStore ds = DataStore.get();
        User u = frame.currentUser;
        StringBuilder sb = new StringBuilder();
        sb.append("Username: ").append(u.username).append("\n");
        sb.append("Role: ").append(u.role).append("\n\n");
        sb.append("Previous Scores:\n");
        for (UUID rid : u.resultIds) {
            QuizResult r = ds.results.get(rid);
            if (r == null) continue;
            sb.append(String.format("%s | Category: %s | Level: %s | Score: %d/%d\n",
                    r.timestamp.toString(), r.category, r.level, r.correct, r.totalQuestions));
        }
        // Levels completed counts
        Map<Level, Long> completed = u.resultIds.stream()
                .map(ds.results::get)
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(r -> r.level, Collectors.counting()));
        sb.append("\nLevels completed:\n");
        for (Level l : Level.values()) sb.append(l).append(": ").append(completed.getOrDefault(l, 0L)).append("\n");

        area.setText(sb.toString());
        area.setCaretPosition(0);
    }
}