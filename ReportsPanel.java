package lnlearningsystem.ui;

import lnlearningsystem.AppFrame;
import javax.swing.*;
import java.awt.*;

public class ReportsPanel extends JPanel {
    AppFrame parent;

    public ReportsPanel(AppFrame parent) {
        this.parent = parent;
        setLayout(new BorderLayout());
        setBackground(new Color(255, 235, 235));

        add(new JLabel("<html><h1>Reports Dashboard (Stub)</h1><p>System reports and analytics would be shown here.</p></html>", SwingConstants.CENTER), BorderLayout.CENTER);

        JButton backBtn = new JButton("Back to Admin Panel");
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(backBtn);
        add(bottom, BorderLayout.SOUTH);

        backBtn.addActionListener(e -> parent.showAdmin());
    }

    // Required method by AppFrame
    public void refresh() {
        // Regenerate or reload report data
        System.out.println("Reports Panel refreshed.");
    }
}