
package com.dharmdev.telephone_simulation.lost_call.ui;

import com.dharmdev.telephone_simulation.lost_call.models.SystemState;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CountersPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public CountersPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("CALL COUNTERS"));

        String[] columns = {"PROCESSED", "COMPLETED", "BLOCKED", "BUSY"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setPreferredScrollableViewportSize(new Dimension(500, 45));

        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void updateCounters(SystemState state) {
        model.setRowCount(0);
        model.addRow(new Object[]{
            state.getProcessed(),
            state.getCompleted(),
            state.getBlocked(),
            state.getBusy()
        });
    }
}