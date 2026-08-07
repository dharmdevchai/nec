package com.dharmdev.telephone_simulation.delay_call.engine;

import com.dharmdev.telephone_simulation.delay_call.models.CallRecord;
import com.dharmdev.telephone_simulation.delay_call.models.SystemState;
import com.dharmdev.telephone_simulation.lost_call.models.SimulationResult;
import java.util.Iterator;
import javax.swing.Timer;

public class SimulationEngine {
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