package com.dharmdev.telephone_simulation.delay_call.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SystemState {
    private int[] lines = {0, 0, 0, 0, 1, 0, 0, 1, 0}; // 8 lines (1-indexed)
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
    public int getBusy() { return busy; }
}