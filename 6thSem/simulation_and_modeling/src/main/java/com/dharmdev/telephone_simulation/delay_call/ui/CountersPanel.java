package com.dharmdev.telephone_simulation.delay_call.ui;

import com.dharmdev.telephone_simulation.delay_call.models.SystemState;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CountersPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public CountersPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("CALL COUNTERS"));
        model = new DefaultTableModel(new String[]{"PROCESSED", "COMPLETED", "BLOCKED", "BUSY"}, 0);
        table = new JTable(model);
        table.setPreferredScrollableViewportSize(new Dimension(500, 45));
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void updateData(SystemState state) {
        model.setRowCount(0);
        model.addRow(new Object[]{state.getProcessed(), state.getCompleted(), state.getBlocked(), state.getBusy()});
    }
}