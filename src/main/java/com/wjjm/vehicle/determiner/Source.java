package com.wjjm.vehicle.determiner;

import androidx.annotation.NonNull;

public final class Source<S> extends Encapsulation<S> {

    public Source(@NonNull S s) {
        super(checkNotNull(s, "s must not be null"));
    }

    public S getSource() {
        return get();
    }

    public void setSource(@NonNull S s) {
        set(checkNotNull(s, "s must not be null"));
    }

    private static <S> S checkNotNull(S s, String message) {
        if (s == null) throw new IllegalArgumentException(message);
        return s;
    }
}
