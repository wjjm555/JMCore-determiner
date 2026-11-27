package com.wjjm.vehicle.determiner.compareimps.number;


import androidx.annotation.NonNull;

import com.wjjm.vehicle.determiner.Compare;
import com.wjjm.vehicle.determiner.Source;
import com.wjjm.vehicle.determiner.Target;

public class NotEqualCompare extends Compare<Number> {

    public NotEqualCompare(@NonNull Target<Number> target) {
        super(target);
    }

    @Override
    public boolean compare(Source<Number> source) {
        if (source == null || source.getSource() == null || target().getTarget() == null) return false;
        return NumberUtil.compare(source.getSource(), target().getTarget()) != 0;
    }
}
