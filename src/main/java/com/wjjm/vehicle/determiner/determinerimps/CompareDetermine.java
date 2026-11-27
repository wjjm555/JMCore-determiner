package com.wjjm.vehicle.determiner.determinerimps;

import com.wjjm.vehicle.determiner.Compare;
import com.wjjm.vehicle.determiner.Determine;

public class CompareDetermine<I> extends Determine<I> {

    private final Compare<I> compare;

    public CompareDetermine(Compare<I> compare) {
        this.compare = compare;
    }

    @Override
    public boolean determine() {
        return compare.compare(getSource());
    }

    @Override
    public void transmissionListener() {
        if (compare != null) compare.target().setListener(getEncapsulationOnSetListener());
    }

}
