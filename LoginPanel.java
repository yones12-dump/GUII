package lnlearningsystem.ui;

import lnlearningsystem.AppFrame;
import lnlearningsystem.DataStore;
import lnlearningsystem.model.User;

import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {
    JTextField usernameField = new JTextField(15);
    JPasswordField passwordField = new JPasswordField(15);
    AppFrame parent;

    public LoginPanel(AppFrame parent) {
        this.parent = parent;
        setLayout(new GridBagLayout());
        setBackground(new Color(220, 240, 255));
        usernameField.setFont(new Font("Arial", Font.PLAIN, 16));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 16));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        add(new JLabel("<html><h1>Quiz App Login</h1></html>"), c);

        c.gridwidth = 1;
        c.gridy++;
        add(new JLabel("Username:"), c);
        c.gridx = 1;
        add(usernameField, c);
        c.gridx = 0; c.gridy++;
        add(new JLabel("Password:"), c);
        c.gridx = 1;
        add(passwordField, c);
        c.gridy++; c.gridx = 0;
        JButton loginBtn = new JButton("Login");
        add(loginBtn, c);
        c.gridx = 1;
        JButton regBtn = new JButton("Register");
        add(regBtn, c);

        loginBtn.addActionListener(e -> doLogin());
        regBtn.addActionListener(e -> parent.showRegister());

        // quick hint
        c.gridy++; c.gridx = 0; c.gridwidth = 2;
        add(new JLabel("Try 'admin/admin' or 'student/student' (sample users)."), c);
    }

    private void doLogin() {
        String u = usernameField.getText().trim();
        String p = new String(passwordField.getPassword());
        if (u.isEmpty() || p.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter username and password.");
            return;
        }
        DataStore ds = DataStore.get();
        User user = ds.users.get(u);
        if (user == null || !user.password.equals(p)) {
            JOptionPane.showMessageDialog(this, "Invalid credentials.");
            return;
        }
       // parent.currentUser = user;
        parent.showMenu();
    }
}