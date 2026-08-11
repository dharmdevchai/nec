package com.kush.telephone_simulation.delay_call;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

class CallsInProgressPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public CallsInProgressPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199)), 
            "CALLS IN PROGRESS", 
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
            javax.swing.border.TitledBorder.DEFAULT_POSITION, 
            new Font("Segoe UI", Font.BOLD, 12), 
            new Color(41, 128, 185)
        ));
        setBackground(Color.WHITE);
        model = new DefaultTableModel(new String[]{"FROM", "TO", "END"}, 0);
        table = new JTable(model);
        styleTable(table);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);
    }

    private void styleTable(JTable t) {
        t.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        t.setRowHeight(24);
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        t.getTableHeader().setBackground(new Color(236, 240, 241));
        t.getTableHeader().setForeground(new Color(44, 62, 80));
        t.setGridColor(new Color(230, 230, 230));
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < t.getColumnCount(); i++) {
            t.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    public void updateData(List<CallRecord> calls) {
        model.setRowCount(0);
        for (CallRecord call : calls) {
            model.addRow(new Object[]{call.getFromLine(), call.getToLine(), call.getValue()});
        }
    }
}

class CallsQueuePanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public CallsQueuePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199)), 
            "DELAYED CALLS", 
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
            javax.swing.border.TitledBorder.DEFAULT_POSITION, 
            new Font("Segoe UI", Font.BOLD, 12), 
            new Color(41, 128, 185)
        ));
        setBackground(Color.WHITE);
        model = new DefaultTableModel(new String[]{"FROM", "TO", "LENGTH"}, 0);
        table = new JTable(model);
        styleTable(table);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);
    }

    private void styleTable(JTable t) {
        t.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        t.setRowHeight(24);
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        t.getTableHeader().setBackground(new Color(236, 240, 241));
        t.getTableHeader().setForeground(new Color(44, 62, 80));
        t.setGridColor(new Color(230, 230, 230));
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < t.getColumnCount(); i++) {
            t.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    public void updateData(List<CallRecord> calls) {
        model.setRowCount(0);
        for (CallRecord call : calls) {
            model.addRow(new Object[]{call.getFromLine(), call.getToLine(), call.getValue()});
        }
    }
}

class ControlPanel extends JPanel {
    private JButton processCallButton;

    public ControlPanel(ActionListener processListener) {
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        setBackground(new Color(245, 247, 250));
        processCallButton = new JButton("Simulate Next Call (Step)");
        processCallButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        processCallButton.setBackground(new Color(41, 128, 185));
        processCallButton.setForeground(Color.WHITE);
        processCallButton.setFocusPainted(false);
        processCallButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        processCallButton.addActionListener(processListener);
        add(processCallButton);
    }
}

class CountersPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public CountersPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199)), 
            "CALL COUNTERS", 
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
            javax.swing.border.TitledBorder.DEFAULT_POSITION, 
            new Font("Segoe UI", Font.BOLD, 12), 
            new Color(41, 128, 185)
        ));
        setBackground(Color.WHITE);
        model = new DefaultTableModel(new String[]{"PROCESSED", "COMPLETED", "BLOCKED", "BUSY"}, 0);
        table = new JTable(model);
        styleTable(table);
        table.setPreferredScrollableViewportSize(new Dimension(500, 42));
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);
    }

    private void styleTable(JTable t) {
        t.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        t.setRowHeight(24);
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        t.getTableHeader().setBackground(new Color(236, 240, 241));
        t.getTableHeader().setForeground(new Color(44, 62, 80));
        t.setGridColor(new Color(230, 230, 230));
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < t.getColumnCount(); i++) {
            t.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    public void updateData(SystemState state) {
        model.setRowCount(0);
        model.addRow(new Object[]{state.getProcessed(), state.getCompleted(), state.getBlocked(), state.getBusy()});
    }
}

class LinesTablePanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;

    public LinesTablePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199)), 
            "LINES", 
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
            javax.swing.border.TitledBorder.DEFAULT_POSITION, 
            new Font("Segoe UI", Font.BOLD, 12), 
            new Color(41, 128, 185)
        ));
        setBackground(Color.WHITE);
        model = new DefaultTableModel(new String[]{"Line", "Status"}, 0);
        table = new JTable(model);
        styleTable(table);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);
    }

    private void styleTable(JTable t) {
        t.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        t.setRowHeight(24);
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        t.getTableHeader().setBackground(new Color(236, 240, 241));
        t.getTableHeader().setForeground(new Color(44, 62, 80));
        t.setGridColor(new Color(230, 230, 230));
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < t.getColumnCount(); i++) {
            t.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    public void updateData(int[] lines) {
        model.setRowCount(0);
        for (int i = 1; i < lines.length; i++) {
            model.addRow(new Object[]{i, lines[i]});
        }
    }
}

class MainFrame extends JFrame {
    private SystemState state;
    private SimulationEngine engine;

    private LinesTablePanel linesPanel;
    private StatusPanel statusPanel;
    private CallsQueuePanel queuePanel;
    private CallsInProgressPanel progressPanel;
    private CountersPanel countersPanel;
    private ControlPanel controlPanel;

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

        JPanel centerGrid = new JPanel(new GridLayout(1, 3, 12, 12));
        centerGrid.setBackground(new Color(245, 247, 250));
        centerGrid.add(statusPanel);
        centerGrid.add(queuePanel);
        centerGrid.add(progressPanel);

        JPanel mainContent = new JPanel(new BorderLayout(12, 12));
        mainContent.setBackground(new Color(245, 247, 250));
        mainContent.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        linesPanel.setPreferredSize(new Dimension(240, 0));
        mainContent.add(linesPanel, BorderLayout.WEST);
        mainContent.add(centerGrid, BorderLayout.CENTER);
        
        controlPanel = new ControlPanel(e -> {
            engine.processNextCall(); 
            refreshUI();
        });

        JPanel southPanel = new JPanel(new BorderLayout(5, 5));
        southPanel.setBackground(new Color(245, 247, 250));
        southPanel.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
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

class StatusPanel extends JPanel {
    private JLabel nextCallLabel, linksLabel, clockLabel;

    public StatusPanel() {
        setLayout(new GridLayout(3, 1, 8, 8));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199)), 
                "NEXT CALL & SYSTEM", 
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
                javax.swing.border.TitledBorder.DEFAULT_POSITION, 
                new Font("Segoe UI", Font.BOLD, 12), 
                new Color(41, 128, 185)
            ), 
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        nextCallLabel = new JLabel();
        linksLabel = new JLabel();
        clockLabel = new JLabel();
        
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 12);
        nextCallLabel.setFont(labelFont);
        linksLabel.setFont(labelFont);
        clockLabel.setFont(labelFont);

        add(nextCallLabel);
        add(linksLabel);
        add(clockLabel);
    }

    public void updateState(SystemState state) {
        nextCallLabel.setText(String.format("<html><b>NEXT CALL:</b> From: %d | To: %d<br/>Length: %d | Arrival: %d</html>",
                state.getNextFrom(), state.getNextTo(), state.getNextLength(), state.getArrivalTime()));
        linksLabel.setText(String.format("<html><b>LINKS:</b> Max No: %d | In Use: %d</html>",
                state.getMaxLinks(), state.getLinksInUse()));
        clockLabel.setText(String.format("<html><b>CLOCK:</b> %d</html>", state.getClock()));
    }
}

class CallRecord {
    private int fromLine;
    private int toLine;
    private int value; 

    public CallRecord(int fromLine, int toLine, int value) {
        this.fromLine = fromLine;
        this.toLine = toLine;
        this.value = value;
    }

    public int getFromLine() { return fromLine; }
    public int getToLine() { return toLine; }
    public int getValue() { return value; }
}

class SystemState {
    private int[] lines = {0, 0, 0, 0, 1, 0, 0, 1, 0}; 
    private int maxLinks = 3;
    private int linksInUse = 1;
    private int clock = 1057;

    private int nextFrom = 3;
    private int nextTo = 6;
    private int nextLength = 98;
    private int arrivalTime = 1063;

    private List<CallRecord> callsInProgress = new ArrayList<>();
    private List<CallRecord> callsQueue = new ArrayList<>();

    private int processed = 132;
    private int completed = 99;
    private int blocked = 5;
    private int busy = 29;

    private Random random = new Random();

    public SystemState() {
        callsInProgress.add(new CallRecord(4, 7, 1075));
        callsQueue.add(new CallRecord(1, 7, 20));
    }

    public void incrementClock() { clock++; }

    public void generateNewCall() {
        nextFrom = 1 + random.nextInt(8);
        nextTo = 1 + random.nextInt(8);
        while (nextTo == nextFrom) {
            nextTo = 1 + random.nextInt(8);
        }
        nextLength = 10 + random.nextInt(50);
        arrivalTime = clock + 5 + random.nextInt(10);
    }

    public int[] getLines() { return lines; }
    public int getMaxLinks() { return maxLinks; }
    public int getLinksInUse() { return linksInUse; }
    public void setLinksInUse(int linksInUse) { this.linksInUse = linksInUse; }
    public int getClock() { return clock; }
    public int getNextFrom() { return nextFrom; }
    public int getNextTo() { return nextTo; }
    public int getNextLength() { return nextLength; }
    public int getArrivalTime() { return arrivalTime; }
    public List<CallRecord> getCallsInProgress() { return callsInProgress; }
    public List<CallRecord> getCallsQueue() { return callsQueue; }
    public int getProcessed() { return processed; }
    public void incrementProcessed() { this.processed++; }
    public int getCompleted() { return completed; }
    public void incrementCompleted() { this.completed++; }
    public int getBlocked() { return blocked; }
    public void incrementBlocked() { this.blocked++; }
    public int getBusy() { return busy; }
}

class SimulationEngine {
    private SystemState state;
    private Runnable onUpdateCallback;
    private Timer timer;

    public SimulationEngine(SystemState state) {
        this.state = state;
    }

    public void setOnUpdateCallback(Runnable callback) {
        this.onUpdateCallback = callback;
    }

    public void processNextCall() {
        state.incrementProcessed();
        int from = state.getNextFrom();
        int to = state.getNextTo();
        int length = state.getNextLength();
        int[] lines = state.getLines();

        boolean linesFree = (lines[from] == 0 && lines[to] == 0);
        boolean linksAvailable = (state.getLinksInUse() < state.getMaxLinks());

        if (linesFree && linksAvailable) {
            lines[from] = 1;
            lines[to] = 1;
            state.setLinksInUse(state.getLinksInUse() + 1);
            int endTime = state.getClock() + length;
            state.getCallsInProgress().add(new CallRecord(from, to, endTime));
        } else {
            state.getCallsQueue().add(new CallRecord(from, to, length));
        }

        state.generateNewCall();
    }

    public void tickClock() {
        state.incrementClock();

        Iterator<CallRecord> iterator = state.getCallsInProgress().iterator();
        while (iterator.hasNext()) {
            CallRecord call = iterator.next();
            if (state.getClock() >= call.getValue()) {
                state.getLines()[call.getFromLine()] = 0;
                state.getLines()[call.getToLine()] = 0;
                state.setLinksInUse(state.getLinksInUse() - 1);
                iterator.remove();
                state.incrementCompleted();
            }
        }

        processQueue();

        if (onUpdateCallback != null) {
            onUpdateCallback.run();
        }
    }

    private void processQueue() {
        if (!state.getCallsQueue().isEmpty() && state.getLinksInUse() < state.getMaxLinks()) {
            CallRecord queuedCall = state.getCallsQueue().get(0);
            int from = queuedCall.getFromLine();
            int to = queuedCall.getToLine();

            if (state.getLines()[from] == 0 && state.getLines()[to] == 0) {
                state.getCallsQueue().remove(0);
                state.getLines()[from] = 1;
                state.getLines()[to] = 1;
                state.setLinksInUse(state.getLinksInUse() + 1);

                int endTime = state.getClock() + queuedCall.getValue();
                state.getCallsInProgress().add(new CallRecord(from, to, endTime));
            }
        }
    }
    
    public void startSimulation() {
        timer = new Timer(1000, e -> {
            tickClock();
            if (onUpdateCallback != null) {
                onUpdateCallback.run();
            }
        });
        timer.start();
    }
}

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}