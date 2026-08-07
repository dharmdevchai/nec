package com.dharmdev.telephone_simulation.delay_call;

import com.dharmdev.telephone_simulation.delay_call.ui.MainFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}