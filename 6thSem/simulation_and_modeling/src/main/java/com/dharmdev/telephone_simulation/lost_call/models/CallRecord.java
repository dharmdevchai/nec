package com.dharmdev.telephone_simulation.lost_call.models;

public class CallRecord {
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
    
