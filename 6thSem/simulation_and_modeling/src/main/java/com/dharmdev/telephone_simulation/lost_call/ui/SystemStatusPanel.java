
package com.dharmdev.telephone_simulation.lost_call.ui;

import com.dharmdev.telephone_simulation.lost_call.models.SystemState;

import javax.swing.*;
import java.awt.*;

public class SystemStatusPanel extends JPanel {
    private JLabel nextCallLabel;
    private JLabel linksLabel;
    private JLabel clockLabel;

    public SystemStatusPanel() {
        setLayout(new GridLayout(3, 1, 8, 8));
        setBorder(BorderFactory.createTitledBorder("NEXT CALL & SYSTEM"));
        
        // Add padding inside the panel
        setBorder(BorderFactory.createCompoundBorder(
            getBorder(), 
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));

        nextCallLabel = new JLabel();
        linksLabel = new JLabel();
        clockLabel = new JLabel();

        add(nextCallLabel);
        add(linksLabel);
        add(clockLabel);
    }

    public void updateState(SystemState state) {
        nextCallLabel.setText(String.format("<html><b>NEXT CALL:</b><br/>From: %d | To: %d<br/>Length: %d | Arrival: %d</html>",
                state.getNextFrom(), state.getNextTo(), state.getNextLength(), state.getArrivalTime()));
        
        linksLabel.setText(String.format("<html><b>LINKS:</b><br/>Max No: %d | In Use: %d</html>",
                state.getMaxLinks(), state.getLinksInUse()));
        
        clockLabel.setText(String.format("<html><b>CLOCK:</b> %d</html>", state.getClock()));
    }
}