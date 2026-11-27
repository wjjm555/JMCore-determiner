package com.wjjm.vehicle.determiner.determinerimps;

import com.wjjm.vehicle.determiner.Determine;
import com.wjjm.vehicle.determiner.Logical;

public class LogicalDetermine<I> extends Determine<I> {

    private final Logical<I> logical;
    private final Determine<I>[] determines;


    @SafeVarargs
    public LogicalDetermine(Logical<I> logical, Determine<I>... determines) {
        this.logical = logical;
        this.determines = determines;
        for (Determine<I> determine : determines) {
            determine.setEncapsulationSetListener(getEncapsulationOnSetListener());
        }
    }

    @Override
    public boolean determine() {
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
