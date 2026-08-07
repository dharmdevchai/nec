package com.dharmdev.telephone_simulation.delay_call.models;

public class CallRecord {
    private int fromLine;
    private int toLine;
    private int value; // End time for active calls, or length for queued calls

    public CallRecord(int fromLine, int toLine, int value) {
        this.fromLine = fromLine;
        this.toLine = toLine;
        this.value = value;
    }

    public int getFromLine() { return fromLine; }
    public int getToLine() { return toLine; }
    public int getValue() { return value; }
}