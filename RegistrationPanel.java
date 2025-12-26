package lnlearningsystem.ui;

import java.awt.*;
import javax.swing.*;
import lnlearningsystem.AppFrame;

public class RegistrationPanel extends JPanel {
    AppFrame frame;

    public RegistrationPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new GridBagLayout());
        setBackground(new Color(255, 240, 220));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        
        JLabel title = new JLabel("<html><h1>Registration (Stub)</h1></html>");
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        add(title, c);

        JLabel info = new JLabel("Registration logic goes here. Press Back to Login.");
        c.gridy = 1;
        add(info, c);

        JButton backBtn = new JButton("Back to Login");
        c.gridy = 2;
        add(backBtn, c);
        
        backBtn.addActionListener(e -> frame.showLogin());
    }
}