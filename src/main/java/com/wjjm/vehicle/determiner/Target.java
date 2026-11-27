package com.wjjm.vehicle.determiner;

import androidx.annotation.NonNull;

public final class Target<T> extends Encapsulation<T> {

    public Target(@NonNull T t) {
        super(checkNotNull(t, "t must not be null"));
    }

    public T getTarget() {
        return get();
    }

    public void setTarget(@NonNull T t) {
        set(checkNotNull(t, "t must not be null"));
    }

    private static <T> T checkNotNull(T t, String message) {
        if (t == null) throw new IllegalArgumentException(message);
        return t;
    }
}
