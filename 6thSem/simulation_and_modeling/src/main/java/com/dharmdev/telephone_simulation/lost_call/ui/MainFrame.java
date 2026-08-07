package com.dharmdev.telephone_simulation.lost_call.ui;

import com.dharmdev.telephone_simulation.lost_call.engine.SimulationEngine;
import com.dharmdev.telephone_simulation.lost_call.models.SimulationResult;
import com.dharmdev.telephone_simulation.lost_call.models.SystemState;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private SystemState systemState;
    private SimulationEngine engine;

    private LinesTablePanel linesPanel;
    private SystemStatusPanel statusPanel;
    private CallsInProgressPanel callsPanel;
    private CountersPanel countersPanel;
    private ControlPanel controlPanel;

    public MainFrame() {
        setTitle("Lost Call Telephone Simulation System - Figure 8-2 Model");
        setSize(950, 600); // Increased width and height to prevent cramping
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        systemState = new SystemState();
        engine = new SimulationEngine(systemState);

        linesPanel = new LinesTablePanel();
        statusPanel = new SystemStatusPanel();
        callsPanel = new CallsInProgressPanel();
        countersPanel = new CountersPanel();
        
        
        
        controlPanel = new ControlPanel(e -> {
            SimulationResult result = engine.processNextCall();
            refreshUI();
            
            if (!result.isSuccess()) {
                JOptionPane.showMessageDialog(this, 
                    String.format("Call Failed (Busy or Blocked)!\nFrom Line: %d\nTo Line: %d", 
                        result.getFromLine(), 
                        result.getToLine()),
                    "Simulation Notice", 
                    JOptionPane.WARNING_MESSAGE);
            }
        });

        // Center split layout for System Status and Calls In Progress
        JPanel centerGrid = new JPanel(new GridLayout(1, 2, 10, 10));
        centerGrid.add(statusPanel);
        centerGrid.add(callsPanel);

        // Main container split: Lines on left, Status/Calls in center
        JPanel mainContentPanel = new JPanel(new BorderLayout(10, 10));
        mainContentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Preferred widths for balance
        linesPanel.setPreferredSize(new Dimension(280, 0));
        mainContentPanel.add(linesPanel, BorderLayout.WEST);
        mainContentPanel.add(centerGrid, BorderLayout.CENTER);

        // South layout containing Counters and Control Button
        JPanel southPanel = new JPanel(new BorderLayout(5, 5));
        southPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        southPanel.add(countersPanel, BorderLayout.CENTER);
        southPanel.add(controlPanel, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(mainContentPanel, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);

        engine.setOnUpdateCallback(this::refreshUI);
        engine.startSimulation();

        refreshUI();
    }

    public void refreshUI() {
        linesPanel.updateData(systemState.getLines());
        statusPanel.updateState(systemState);
        callsPanel.updateCalls(systemState.getCallsInProgress());
        countersPanel.updateCounters(systemState);
    }
}