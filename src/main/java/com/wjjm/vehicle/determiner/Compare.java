package com.wjjm.vehicle.determiner;

import androidx.annotation.NonNull;

public abstract class Compare<I> {

    private final Target<I> target;

    public Compare(@NonNull Target<I> target) {
        this.target = target;
    }

    public abstract boolean compare(Source<I> source);

    public final Target<I> target() {
        return target;
    }
}
