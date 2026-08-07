package com.dharmdev.telephone_simulation.delay_call.ui;

import com.dharmdev.telephone_simulation.delay_call.engine.SimulationEngine;
import com.dharmdev.telephone_simulation.delay_call.models.SystemState;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private SystemState state;
    private SimulationEngine engine;

    private LinesTablePanel linesPanel;
    private StatusPanel statusPanel;
    private CallsQueuePanel queuePanel;
    private CallsInProgressPanel progressPanel;
    private CountersPanel countersPanel;
    private ControlPanel controlPanel;

    private Timer autoTimer;
    private JButton stopAutoBtn;

    public MainFrame() {
        setTitle("Simulation System - Auto Simulation");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        state = new SystemState();
        engine = new SimulationEngine(state);

        linesPanel = new LinesTablePanel();
        statusPanel = new StatusPanel();
        queuePanel = new CallsQueuePanel();
        progressPanel = new CallsInProgressPanel();
        countersPanel = new CountersPanel();

        JPanel centerGrid = new JPanel(new GridLayout(1, 3, 8, 8));
        centerGrid.add(statusPanel);
        centerGrid.add(queuePanel);
        centerGrid.add(progressPanel);

        JPanel mainContent = new JPanel(new BorderLayout(10, 10));
        mainContent.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        linesPanel.setPreferredSize(new Dimension(240, 0));
        mainContent.add(linesPanel, BorderLayout.WEST);
        mainContent.add(centerGrid, BorderLayout.CENTER);
        
        controlPanel = new ControlPanel(e -> {
            engine.processNextCall(); refreshUI();
          
        });



      


        JPanel southPanel = new JPanel(new BorderLayout(5, 5));
        southPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        southPanel.add(countersPanel, BorderLayout.CENTER);
        southPanel.add(controlPanel, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(mainContent, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);

        engine.setOnUpdateCallback(this::refreshUI);
        engine.startSimulation();
        refreshUI();
        
    }

    public void refreshUI() {
        linesPanel.updateData(state.getLines());
        statusPanel.updateState(state);
        queuePanel.updateData(state.getCallsQueue());
        progressPanel.updateData(state.getCallsInProgress());
        countersPanel.updateData(state);
    }
}