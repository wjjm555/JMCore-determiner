package com.wjjm.vehicle.determiner;

import androidx.annotation.NonNull;

public final class Target<T> extends Encapsulation<T> {

    public Target(@NonNull T t) {
        super(t);
    }

    public T getTarget() {
        return get();
    }

    public void setTarget(@NonNull T t) {
        set(t);
    }
}
