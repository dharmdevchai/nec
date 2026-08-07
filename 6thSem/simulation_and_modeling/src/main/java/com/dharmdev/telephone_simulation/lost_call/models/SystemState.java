package com.dharmdev.telephone_simulation.lost_call.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class SystemState {
    private int[] lines = {0, 0, 0, 0, 0, 0, 0, 0, 0}; // 8 lines (1-indexed)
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

    // Getters and Setters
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