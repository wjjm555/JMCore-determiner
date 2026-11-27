package com.wjjm.vehicle.determiner;

public abstract class Logical<I> {

    public abstract boolean logical(Source<I> source, Determine<I>... determines);
}
