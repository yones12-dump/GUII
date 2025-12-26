package lnlearningsystem.ui;

import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import lnlearningsystem.AppFrame;
import lnlearningsystem.DataStore;
import lnlearningsystem.model.QuizResult;

public class LeaderboardPanel extends JPanel {
    AppFrame frame;
    JTable table;
    LeaderboardModel model;

    public LeaderboardPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));
        add(new JLabel("<html><h2>Leaderboard</h2></html>"), BorderLayout.NORTH);
        model = new LeaderboardModel();
        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(25);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JButton back = new JButton("Back");
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(back);
        add(bottom, BorderLayout.SOUTH);
        back.addActionListener(e -> frame.showMenu());
    }

    public void refresh() {
        model.reload();
    }

    static class LeaderboardModel extends AbstractTableModel {
        List<QuizResult> rows = new ArrayList<>();
        String[] cols = {"User", "Category", "Level", "Score", "Date"};

        void reload() {
            DataStore ds = DataStore.get();
            rows = new ArrayList<>(ds.results.values());
            rows.sort(Comparator.comparingDouble((QuizResult r) -> (double) r.correct / r.totalQuestions).reversed());
            fireTableDataChanged();
        }

        public int getRowCount() { return rows.size(); }
        public int getColumnCount() { return cols.length; }
        public String getColumnName(int c) { return cols[c]; }
        public Object getValueAt(int r, int c) {
            QuizResult qr = rows.get(r);
            switch (c) {
                case 0: return qr.username;
                case 1: return qr.category;
                case 2: return qr.level;
                case 3: return qr.correct + "/" + qr.totalQuestions;
                case 4: return qr.timestamp.toLocalDate().toString();
            }
            return "";
        }
    }
}