package com.wjjm.vehicle.determiner;

import com.wjjm.vehicle.determiner.Encapsulation.OnSetListener;

public abstract class Determine<I> {

    private Source<I> source;

    private DetermineListener determineListener;

    private InnerOnSetListener onEncapsulationSetListener = new InnerOnSetListener();

    public final boolean determine(Source<I> i) {
        if (i == null) throw new IllegalArgumentException("source must not be null");
        source(i);
        return determine();
    }

    public abstract boolean determine();

    public abstract void transmissionListener();

    public final void bindSource(I i) {
        bindSource(new Source<>(i));
    }

    public final void bindSource(Source<I> i) {
        if (i == null) throw new IllegalArgumentException("source must not be null");
        source(i);
        i.setListener(onEncapsulationSetListener);
    }

    protected final void source(Source<I> i) {
        this.source = i;
    }

    public final void setDetermineListener(DetermineListener listener) {
        this.determineListener = listener;
        transmissionListener();
    }

    public final void setEncapsulationSetListener(InnerOnSetListener onSetListener) {
        this.onEncapsulationSetListener = onSetListener;
    }

    public final InnerOnSetListener getEncapsulationOnSetListener() {
        return onEncapsulationSetListener;
    }

    public final DetermineListener getDetermineListener() {
        return determineListener;
    }

    protected final Source<I> getSource() {
        return source;
    }

    private final class InnerOnSetListener implements OnSetListener {
        @Override
        public void onSet() {
            if (determineListener != null) determineListener.onDetermine(determine());
        }
    }
}
