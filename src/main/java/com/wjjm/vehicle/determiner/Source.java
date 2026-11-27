package com.wjjm.vehicle.determiner;

import androidx.annotation.NonNull;

public final class Source<S> extends Encapsulation<S> {

    public Source(@NonNull S s) {
        super(s);
    }

    public S getSource() {
        return get();
    }

    public void setSource(@NonNull S s) {
        set(s);
    }
}
