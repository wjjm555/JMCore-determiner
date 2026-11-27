package com.wjjm.vehicle.determiner;

public abstract class Encapsulation<D> {

    private OnSetListener onSetListener;

    private D d;

    public Encapsulation(D d) {
        set(d);
    }

    public Encapsulation() {
    }

    protected final void set(D d) {
        this.d = d;
        onSet();
    }

    protected final D get() {
        return d;
    }

    protected void onSet() {
        if (onSetListener != null)
            onSetListener.onSet();
    }

    public final void setListener(OnSetListener onSetListener) {
        this.onSetListener = onSetListener;
    }

    public interface OnSetListener {
        void onSet();
    }
}
