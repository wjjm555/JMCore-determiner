package com.wjjm.vehicle.determiner.determinerimps;

import com.wjjm.vehicle.determiner.Target;
import com.wjjm.vehicle.determiner.compareimps.number.GreaterCompare;

public class GreaterDetermine extends CompareDetermine<Number> {
    public GreaterDetermine(Target<Number> target) {
        super(new GreaterCompare(target));
    }
}
