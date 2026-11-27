package com.wjjm.vehicle.determiner.determinerimps;

import com.wjjm.vehicle.determiner.Determine;
import com.wjjm.vehicle.determiner.Logical;

public class LogicalDetermine<I> extends Determine<I> {

    private final Logical<I> logical;
    private final Determine<I>[] determines;


    @SafeVarargs
    public LogicalDetermine(Logical<I> logical, Determine<I>... determines) {
        if (logical == null) throw new IllegalArgumentException("logical must not be null");
        if (determines == null) throw new IllegalArgumentException("determines must not be null");
        this.logical = logical;
        this.determines = determines;
        for (Determine<I> determine : determines) {
            if (determine == null) throw new IllegalArgumentException("determines must not contain null");
            determine.setEncapsulationSetListener(getEncapsulationOnSetListener());
        }
    }

    @Override
    public boolean determine() {
        if (getSource() == null) return false;
        return logical.logical(getSource(), determines);
    }

    @Override
    public void transmissionListener() {
        for (Determine<I> determine : determines) {
            determine.setDetermineListener(getDetermineListener());
            determine.setEncapsulationSetListener(getEncapsulationOnSetListener());
            determine.transmissionListener();
        }
    }
}
