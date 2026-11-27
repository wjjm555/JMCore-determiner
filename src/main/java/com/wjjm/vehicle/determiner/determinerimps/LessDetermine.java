package com.wjjm.vehicle.determiner.determinerimps;

import com.wjjm.vehicle.determiner.Target;
import com.wjjm.vehicle.determiner.compareimps.number.LessCompare;

public class LessDetermine extends CompareDetermine<Number> {
    public LessDetermine(Target<Number> target) {
        super(new LessCompare(target));
    }
}
