
package com.dharmdev.telephone_simulation.delay_call.ui;

import com.dharmdev.telephone_simulation.delay_call.models.CallRecord;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DelayedCallsPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public DelayedCallsPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("DELAYED CALLS"));

        String[] columns = {"FROM", "TO", "LENGTH"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    public void updateDelayedCalls(List<CallRecord> delayedCalls) {
        model.setRowCount(0);
        for (CallRecord call : delayedCalls) {
            model.addRow(new Object[]{call.getFromLine(), call.getToLine(), call.getValue()});
        }
    }
}