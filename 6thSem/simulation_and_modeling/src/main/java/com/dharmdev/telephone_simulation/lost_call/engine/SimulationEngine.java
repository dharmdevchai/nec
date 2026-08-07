
package com.dharmdev.telephone_simulation.lost_call.engine;

import com.dharmdev.telephone_simulation.lost_call.models.CallRecord;
import com.dharmdev.telephone_simulation.lost_call.models.SimulationResult;
import com.dharmdev.telephone_simulation.lost_call.models.SystemState;
import javax.swing.*;
import java.util.Iterator;

public class SimulationEngine {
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
                // Free up lines and links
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

        // Validation 1: Check if calling line or receiving line is already busy (Lost Call: Busy)
        if (lines[from] == 1 || lines[to] == 1) {
            state.incrementBusy();
            state.generateNewCall();
            return new SimulationResult(false, from, to);
        }

        // Validation 2: Check if maximum links capacity is reached (Lost Call: Blocked)
        if (state.getLinksInUse() >= state.getMaxLinks()) {
            state.incrementBlocked();
            state.generateNewCall();
            return new SimulationResult(false, from, to);
        }

        // Successfully Connected Call Validation & Placement
        lines[from] = 1;
        lines[to] = 1;
        state.setLinksInUse(state.getLinksInUse() + 1);

        int endTime = state.getClock() + state.getNextLength();
        state.getCallsInProgress().add(new CallRecord(from, to, endTime));

        // Generate next incoming call parameters
        state.generateNewCall();
        return new SimulationResult(true, from, to);
    }
}