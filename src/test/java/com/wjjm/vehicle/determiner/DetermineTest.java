package com.wjjm.vehicle.determiner;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class DetermineTest {

    private static class FixedDetermine extends Determine<Number> {

        private final boolean result;

        FixedDetermine(boolean result) {
            this.result = result;
        }

        @Override
        public boolean determine() {
            return result;
        }

        @Override
        public void transmissionListener() {
        }
    }

    private static List<Boolean> collect() {
        return new ArrayList<>();
    }

    @Test
    public void testDetermineWithSource() {
        assertTrue(new FixedDetermine(true).determine(new Source<>(1)));
        assertFalse(new FixedDetermine(false).determine(new Source<>(1)));
    }

    @Test
    public void testDetermineWithSourceKeepsSource() {
        FixedDetermine determine = new FixedDetermine(true);
        Source<Number> source = new Source<>(1);
        determine.determine(source);
        assertSame(source, determine.getSource());
    }

    @Test
    public void testDetermineWithSourceDoesNotWireListener() {
        FixedDetermine determine = new FixedDetermine(true);
        Source<Number> source = new Source<>(1);
        List<Boolean> collect = collect();
        determine.setDetermineListener(collect::add);
        determine.determine(source);
        source.setSource(2);
        assertTrue(collect.isEmpty());
    }

    @Test
    public void testBindSourceWiresListener() {
        FixedDetermine determine = new FixedDetermine(true);
        Source<Number> source = new Source<>(1);
        List<Boolean> collect = collect();
        determine.bindSource(source);
        determine.setDetermineListener(collect::add);
        source.setSource(2);
        assertEquals(1, collect.size());
        assertTrue(collect.get(0));
    }

    @Test
    public void testBindSourceValueConvenience() {
        FixedDetermine determine = new FixedDetermine(true);
        determine.bindSource(5);
        assertEquals(5, determine.getSource().getSource());
    }

    @Test
    public void testListenerReplace() {
        FixedDetermine determine = new FixedDetermine(true);
        Source<Number> source = new Source<>(1);
        determine.bindSource(source);
        List<Boolean> first = collect();
        List<Boolean> second = collect();
        determine.setDetermineListener(first::add);
        determine.setDetermineListener(second::add);
        source.setSource(2);
        assertTrue(first.isEmpty());
        assertEquals(1, second.size());
    }
}
