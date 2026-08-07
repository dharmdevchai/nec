
package com.dharmdev.telephone_simulation.delay_call.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class ControlPanel extends JPanel {
    private JButton processCallButton;

    public ControlPanel(ActionListener processListener) {
        setLayout(new FlowLayout(FlowLayout.CENTER));
        processCallButton = new JButton("Simulate Next Call (Step)");
        processCallButton.addActionListener(processListener);
        add(processCallButton);
    }
}
