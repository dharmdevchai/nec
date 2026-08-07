package com.dharmdev.telephone_simulation.lost_call.models;

public class SimulationResult {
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