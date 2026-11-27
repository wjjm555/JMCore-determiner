package com.wjjm.vehicle.determiner.compareimps.number;

import androidx.annotation.NonNull;

import com.wjjm.vehicle.determiner.Compare;
import com.wjjm.vehicle.determiner.Source;
import com.wjjm.vehicle.determiner.Target;

public class EqualCompare extends Compare<Number> {

    public EqualCompare(@NonNull Target<Number> target) {
        super(target);
    }

    @Override
    public boolean compare(Source<Number> source) {
        return NumberUtil.compare(source.getSource(), target().getTarget()) == 0;
    }
}
