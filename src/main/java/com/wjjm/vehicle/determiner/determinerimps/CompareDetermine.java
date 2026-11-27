package com.wjjm.vehicle.determiner.determinerimps;

import com.wjjm.vehicle.determiner.Compare;
import com.wjjm.vehicle.determiner.Determine;

public class CompareDetermine<I> extends Determine<I> {

    private final Compare<I> compare;

    public CompareDetermine(Compare<I> compare) {
        if (compare == null) throw new IllegalArgumentException("compare must not be null");
        this.compare = compare;
    }

    @Override
    public boolean determine() {
        if (getSource() == null) return false;
        return compare.compare(getSource());
    }

    @Override
    public void transmissionListener() {
        compare.target().setListener(getEncapsulationOnSetListener());
    }

}
