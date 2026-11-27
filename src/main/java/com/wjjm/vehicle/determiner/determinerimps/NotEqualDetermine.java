package com.wjjm.vehicle.determiner.determinerimps;

import com.wjjm.vehicle.determiner.Target;
import com.wjjm.vehicle.determiner.compareimps.number.NotEqualCompare;

public class NotEqualDetermine extends CompareDetermine<Number> {
    public NotEqualDetermine(Target<Number> target) {
        super(new NotEqualCompare(target));
    }
}
