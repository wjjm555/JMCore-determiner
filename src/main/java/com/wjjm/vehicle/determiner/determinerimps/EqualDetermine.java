package com.wjjm.vehicle.determiner.determinerimps;

import com.wjjm.vehicle.determiner.Target;
import com.wjjm.vehicle.determiner.compareimps.number.EqualCompare;

public class EqualDetermine extends CompareDetermine<Number> {

    public EqualDetermine(Target<Number> target) {
        super(new EqualCompare(target));
    }
}
