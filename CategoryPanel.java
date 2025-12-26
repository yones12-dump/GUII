package lnlearningsystem.ui;

import lnlearningsystem.AppFrame;
import lnlearningsystem.DataStore;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CategoryPanel extends JPanel {
    //AppFrame parent;
    JComboBox<String> categoryCombo = new JComboBox<>();
    JButton nextBtn = new JButton("Next");
    JButton backBtn = new JButton("Back");

    public CategoryPanel(AppFrame parent) {
       // this.parent = parent;
        setLayout(new GridBagLayout());
        setBackground(new Color(230, 255, 230));
        categoryCombo.setFont(new Font("Arial", Font.PLAIN, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.gridx = 0; c.gridy = 0;
        add(new JLabel("<html><h2>Select Category</h2></html>"), c);
        c.gridy++;
        add(categoryCombo, c);
        c.gridy++;
        add(nextBtn, c);
        c.gridx = 1;
        add(backBtn, c);

        nextBtn.addActionListener(e -> {
            String cat = (String) categoryCombo.getSelectedItem();
            if (cat == null) {
                JOptionPane.showMessageDialog(this, "No categories available.");
                return;
            }
            parent.showLevel(cat);
        });
        backBtn.addActionListener(e -> parent.showMenu());
    }

    public void refresh() {
        categoryCombo.removeAllItems();
        DataStore ds = DataStore.get();
        List<String> cats = ds.getCategories();
        for (String c : cats) categoryCombo.addItem(c);
    }
}