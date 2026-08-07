package com.dharmdev.telephone_simulation.delay_call.ui;

import com.dharmdev.telephone_simulation.delay_call.models.CallRecord;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CallsInProgressPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public CallsInProgressPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("CALLS IN PROGRESS"));
        model = new DefaultTableModel(new String[]{"FROM", "TO", "END"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void updateData(List<CallRecord> calls) {
        model.setRowCount(0);
        for (CallRecord call : calls) {
            model.addRow(new Object[]{call.getFromLine(), call.getToLine(), call.getValue()});
        }
    }
}