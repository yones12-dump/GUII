package lnlearningsystem.ui;

import lnlearningsystem.model.Question;
import lnlearningsystem.model.Level;
import javax.swing.*;
import java.awt.*;
import java.awt.Window;

public class QuestionFormDialog extends JDialog {
    JTextField categoryField = new JTextField(15);
    JComboBox<String> levelCombo = new JComboBox<>(new String[] {"Beginner", "Intermediate", "Advanced"});
    JTextArea questionArea = new JTextArea(3, 30);
    JTextField[] optFields = new JTextField[4];
    JComboBox<String> answerCombo = new JComboBox<>(new String[] {"A","B","C","D"});
    JButton saveBtn = new JButton("Save");
    JButton cancelBtn = new JButton("Cancel");
    public Question savedQuestion = null;
    Question editing;

    public QuestionFormDialog(Window owner, Question q) {
        super(owner, "Question Form", ModalityType.APPLICATION_MODAL);
        editing = q;
        setLayout(new BorderLayout());
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.gridx = 0; c.gridy = 0; c.anchor = GridBagConstraints.WEST;
        form.add(new JLabel("Category:"), c);
        c.gridx = 1; form.add(categoryField, c);
        c.gridx = 0; c.gridy++; form.add(new JLabel("Level:"), c);
        c.gridx = 1; form.add(levelCombo, c);
        c.gridx = 0; c.gridy++; form.add(new JLabel("Question:"), c);
        c.gridx = 1; form.add(new JScrollPane(questionArea), c);

        for (int i=0;i<4;i++) {
            c.gridx = 0; c.gridy++;
            form.add(new JLabel("Option " + (char)('A'+i) + ":"), c);
            c.gridx = 1;
            optFields[i] = new JTextField(30);
            form.add(optFields[i], c);
        }
        c.gridx = 0; c.gridy++;
        form.add(new JLabel("Correct Answer:"), c);
        c.gridx = 1;
        form.add(answerCombo, c);

        add(form, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(saveBtn); bottom.add(cancelBtn);
        add(bottom, BorderLayout.SOUTH);

        if (q != null) {
            categoryField.setText(q.category);
            String lvlStr = "Beginner";
            if (q.level == Level.INTERMEDIATE) lvlStr = "Intermediate";
            else if (q.level == Level.ADVANCED) lvlStr = "Advanced";
            levelCombo.setSelectedItem(lvlStr);
            questionArea.setText(q.text);
            for (int i=0;i<4;i++) optFields[i].setText(q.options[i]);
            answerCombo.setSelectedIndex(q.correctIndex);
        }

        saveBtn.addActionListener(e -> doSave());
        cancelBtn.addActionListener(e -> { savedQuestion = null; setVisible(false); });
        pack();
        setLocationRelativeTo(owner);
    }

    void doSave() {
        String cat = categoryField.getText().trim();
        String qtxt = questionArea.getText().trim();
        if (cat.isEmpty() || qtxt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Category and question text required.");
            return;
        }
        String[] opts = new String[4];
        for (int i=0;i<4;i++) {
            opts[i] = optFields[i].getText().trim();
            if (opts[i].isEmpty()) {
                JOptionPane.showMessageDialog(this, "All options are required.");
                return;
            }
        }
        String selLvl = (String) levelCombo.getSelectedItem();
        Level lvl;
        if ("Intermediate".equals(selLvl)) lvl = Level.INTERMEDIATE;
        else if ("Advanced".equals(selLvl)) lvl = Level.ADVANCED;
        else lvl = Level.BEGINNER;
        int ans = answerCombo.getSelectedIndex();
        if (editing == null) {
            // Changed Question to Questions
            savedQuestion = new Question(cat, lvl, qtxt, opts[0], opts[1], opts[2], opts[3], ans);
        } else {
            editing.category = cat;
            editing.level = lvl;
            editing.text = qtxt;
            editing.options = opts;
            editing.correctIndex = ans;
            savedQuestion = editing;
        }
        setVisible(false);
    }
}