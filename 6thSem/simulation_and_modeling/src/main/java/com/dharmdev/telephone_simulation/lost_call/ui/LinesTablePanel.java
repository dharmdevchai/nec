
package com.dharmdev.telephone_simulation.lost_call.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LinesTablePanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public LinesTablePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("LINES"));

        String[] columns = {"Line", "Status"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void updateData(int[] lines) {
        model.setRowCount(0);
        for (int i = 1; i < lines.length; i++) {
            model.addRow(new Object[]{i, lines[i]});
        }
    }
}