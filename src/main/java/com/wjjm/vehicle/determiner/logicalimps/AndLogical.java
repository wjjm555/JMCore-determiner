package com.wjjm.vehicle.determiner.logicalimps;

import com.wjjm.vehicle.determiner.Determine;
import com.wjjm.vehicle.determiner.Logical;
import com.wjjm.vehicle.determiner.Source;

public class AndLogical<I> extends Logical<I> {
    @Override
    public boolean logical(Source<I> source, Determine<I>... determines) {
        boolean result = true;
        for (Determine<I> determine : determines) {
            result = result && determine.determine(source);
        }
        return result;
    }
}
