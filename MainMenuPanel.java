package lnlearningsystem.ui;

import java.awt.*;
import javax.swing.*;
import lnlearningsystem.AppFrame;
import lnlearningsystem.model.Role;

public class MainMenuPanel extends JPanel {
    AppFrame frame;
    JLabel welcomeLabel = new JLabel();

    public MainMenuPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());
        setBackground(new Color(255, 250, 230));
        welcomeLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(welcomeLabel);
        add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(0,1,8,8));
        JButton startQuizBtn = new JButton("Start Quiz");
        JButton leaderboardBtn = new JButton("Leaderboard");
        JButton profileBtn = new JButton("Profile");
        JButton adminBtn = new JButton("Admin Panel");

        center.add(startQuizBtn);
        center.add(leaderboardBtn);
        center.add(profileBtn);
        center.add(adminBtn);

        add(center, BorderLayout.CENTER);

        startQuizBtn.addActionListener(e -> frame.showCategory());
        leaderboardBtn.addActionListener(e -> frame.showLeaderboard());
        profileBtn.addActionListener(e -> frame.showProfile());
        adminBtn.addActionListener(e -> {
            if (frame.currentUser.role == Role.TEACHER) frame.showAdmin();
            else JOptionPane.showMessageDialog(this, "Admin panel only for teachers.");
        });

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton logout = new JButton("Logout");
        bottom.add(logout);
        add(bottom, BorderLayout.SOUTH);
        logout.addActionListener(e -> {
            frame.currentUser = null;
            frame.showLogin();
        });
    }

    public void refresh() {
        welcomeLabel.setText("<html><h2>Welcome, " + frame.currentUser.username + " (" + frame.currentUser.role + ")</h2></html>");
    }
}