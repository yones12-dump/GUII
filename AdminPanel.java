package lnlearningsystem.ui;

import lnlearningsystem.AppFrame;
import javax.swing.*;
import java.awt.*;

public class AdminPanel extends JPanel {
    //AppFrame parent;
    JButton manageQBtn = new JButton("Manage Questions");
    JButton reportsBtn = new JButton("Reports");
    JButton backBtn = new JButton("Back");

    public AdminPanel(AppFrame parent) {
       // this.parent = parent;
        setLayout(new GridBagLayout());
        setBackground(new Color(255, 240, 245));
        manageQBtn.setFont(new Font("Arial", Font.BOLD, 16));
        reportsBtn.setFont(new Font("Arial", Font.BOLD, 16));
        backBtn.setFont(new Font("Arial", Font.PLAIN, 14));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8,8,8,8);
        c.gridx = 0; c.gridy = 0;
        add(new JLabel("<html><h2>Admin Dashboard</h2></html>"), c);
        c.gridy++;
        add(manageQBtn, c);
        c.gridy++;
        add(reportsBtn, c);
        c.gridy++;
        add(backBtn, c);

        manageQBtn.addActionListener(e -> parent.showQuestionsManager());
        reportsBtn.addActionListener(e -> parent.showReports());
        backBtn.addActionListener(e -> parent.showMenu());
    }

    public void refresh() {
        // nothing for now
    }
}