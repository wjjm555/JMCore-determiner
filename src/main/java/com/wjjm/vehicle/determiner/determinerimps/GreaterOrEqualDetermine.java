package com.wjjm.vehicle.determiner.determinerimps;

import com.wjjm.vehicle.determiner.Target;
import com.wjjm.vehicle.determiner.logicalimps.OrLogical;

public class GreaterOrEqualDetermine extends LogicalDetermine<Number> {

    public GreaterOrEqualDetermine(Target<Number> target) {
        super(new OrLogical<>(), new GreaterDetermine(target), new EqualDetermine(target));
    }
}
