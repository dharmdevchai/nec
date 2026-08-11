package com.kush.telephone_simulation.lost_call;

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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

// UI

// CallsInProgress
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

        String[] columns = {"FROM", "TO", "END"};
        model = new DefaultTableModel(columns, 0);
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

    public void updateCalls(List<CallRecord> calls) {
        model.setRowCount(0);
        for (CallRecord call : calls) {
            model.addRow(new Object[]{call.getFromLine(), call.getToLine(), call.getEndTime()});
        }
    }
}

// ControlPanel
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

// CounterPanel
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

        String[] columns = {"PROCESSED", "COMPLETED", "BLOCKED", "BUSY"};
        model = new DefaultTableModel(columns, 0);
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

        String[] columns = {"Line", "Status"};
        model = new DefaultTableModel(columns, 0);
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
    private SystemState systemState;
    private SimulationEngine engine;

    private LinesTablePanel linesPanel;
    private SystemStatusPanel statusPanel;
    private CallsInProgressPanel callsPanel;
    private CountersPanel countersPanel;
    private ControlPanel controlPanel;

    public MainFrame() {
        setTitle("Lost Call Telephone Simulation System - Modern Interface");
        setSize(980, 620);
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

        JPanel centerGrid = new JPanel(new GridLayout(1, 2, 12, 12));
        centerGrid.setBackground(new Color(245, 247, 250));
        centerGrid.add(statusPanel);
        centerGrid.add(callsPanel);

        JPanel mainContentPanel = new JPanel(new BorderLayout(12, 12));
        mainContentPanel.setBackground(new Color(245, 247, 250));
        mainContentPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        
        linesPanel.setPreferredSize(new Dimension(280, 0));
        mainContentPanel.add(linesPanel, BorderLayout.WEST);
        mainContentPanel.add(centerGrid, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout(5, 5));
        southPanel.setBackground(new Color(245, 247, 250));
        southPanel.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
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

class SystemStatusPanel extends JPanel {
    private JLabel nextCallLabel;
    private JLabel linksLabel;
    private JLabel clockLabel;

    public SystemStatusPanel() {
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

// Models
class CallRecord {
    private int fromLine;
    private int toLine;
    private int endTime;

    public CallRecord(int fromLine, int toLine, int endTime) {
        this.fromLine = fromLine;
        this.toLine = toLine;
        this.endTime = endTime;
    }

    public int getFromLine() { return fromLine; }
    public int getToLine() { return toLine; }
    public int getEndTime() { return endTime; }
}

class SimulationResult {
    private boolean success;
    private int fromLine;
    private int toLine;

    public SimulationResult(boolean success, int fromLine, int toLine) {
        this.success = success;
        this.fromLine = fromLine;
        this.toLine = toLine;
    }

    public boolean isSuccess() { return success; }
    public int getFromLine() { return fromLine; }
    public int getToLine() { return toLine; }
}

class SystemState {
    private int[] lines = {0, 0, 0, 0, 0, 0, 0, 0, 0}; 
    private int maxLinks = 3;
    private int linksInUse = 0;
    private int clock = 1000;

    private int nextFrom = 1;
    private int nextTo = 4;
    private int nextLength = 15;
    private int arrivalTime = 1005;

    private List<CallRecord> callsInProgress = new ArrayList<>();

    private int processed = 0;
    private int completed = 0;
    private int blocked = 0;
    private int busy = 0;

    private Random random = new Random();

    public void generateNewCall() {
        nextFrom = random.nextInt(1, 8);
        nextTo = random.nextInt(1, 8);
        while (nextTo == nextFrom) {
            nextTo = random.nextInt(1, 8);
        }
        nextLength = 10 + random.nextInt(1, 20);
        arrivalTime = clock + random.nextInt(1, 5);
    }

    public void incrementClock() {
        clock++;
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
    
    public int getProcessed() { return processed; }
    public void incrementProcessed() { this.processed++; }
    public int getCompleted() { return completed; }
    public void incrementCompleted() { this.completed++; }
    public int getBlocked() { return blocked; }
    public void incrementBlocked() { this.blocked++; }
    public int getBusy() { return busy; }
    public void incrementBusy() { this.busy++; }
}

class SimulationEngine {
    private SystemState state;
    private Timer timer;
    private Runnable onUpdateCallback;

    public SimulationEngine(SystemState state) {
        this.state = state;
    }

    public void setOnUpdateCallback(Runnable callback) {
        this.onUpdateCallback = callback;
    }

    public void startSimulation() {
        timer = new Timer(1000, e -> {
            state.incrementClock();
            checkCompletedCalls();
            if (onUpdateCallback != null) {
                onUpdateCallback.run();
            }
        });
        timer.start();
    }

    private void checkCompletedCalls() {
        Iterator<CallRecord> iterator = state.getCallsInProgress().iterator();
        while (iterator.hasNext()) {
            CallRecord call = iterator.next();
            if (state.getClock() >= call.getEndTime()) {
                state.getLines()[call.getFromLine()] = 0;
                state.getLines()[call.getToLine()] = 0;
                state.setLinksInUse(state.getLinksInUse() - 1);
                iterator.remove();
                state.incrementCompleted();
            }
        }
    }

    public SimulationResult processNextCall() {
        state.incrementProcessed();
        int from = state.getNextFrom();
        int to = state.getNextTo();
        int[] lines = state.getLines();

        if (lines[from] == 1 || lines[to] == 1) {
            state.incrementBusy();
            state.generateNewCall();
            return new SimulationResult(false, from, to);
        }

        if (state.getLinksInUse() >= state.getMaxLinks()) {
            state.incrementBlocked();
            state.generateNewCall();
            return new SimulationResult(false, from, to);
        }

        lines[from] = 1;
        lines[to] = 1;
        state.setLinksInUse(state.getLinksInUse() + 1);

        int endTime = state.getClock() + state.getNextLength();
        state.getCallsInProgress().add(new CallRecord(from, to, endTime));

        state.generateNewCall();
        return new SimulationResult(true, from, to);
    }
}

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}