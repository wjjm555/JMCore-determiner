package com.wjjm.vehicle.determiner.determinerimps;

import com.wjjm.vehicle.determiner.Target;
import com.wjjm.vehicle.determiner.logicalimps.OrLogical;

public class LessOrEqualDetermine extends LogicalDetermine<Number> {

    public LessOrEqualDetermine(Target<Number> target) {
        super(new OrLogical<>(), new LessDetermine(target), new EqualDetermine(target));
    }
}
