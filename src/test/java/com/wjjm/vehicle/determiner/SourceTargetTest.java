package com.wjjm.vehicle.determiner;

import org.junit.Test;

import static org.junit.Assert.*;

public class SourceTargetTest {

    @Test
    public void testSourceConstructorAndGet() {
        Source<Integer> source = new Source<>(5);
        assertEquals(Integer.valueOf(5), source.getSource());
    }

    @Test
    public void testSourceSetFiresListener() {
        Source<Integer> source = new Source<>(1);
        int[] count = {0};
        source.setListener(() -> count[0]++);
        source.setSource(2);
        assertEquals(1, count[0]);
    }

    @Test
    public void testTargetConstructorAndGet() {
        Target<Integer> target = new Target<>(5);
        assertEquals(Integer.valueOf(5), target.getTarget());
    }

    @Test
    public void testTargetSetFiresListener() {
        Target<Integer> target = new Target<>(1);
        int[] count = {0};
        target.setListener(() -> count[0]++);
        target.setTarget(2);
        assertEquals(1, count[0]);
    }

    @Test
    public void testSetWithoutListenerDoesNotCrash() {
        Source<Integer> source = new Source<>(1);
        source.setSource(2);
        Target<Integer> target = new Target<>(1);
        target.setTarget(2);
        assertEquals(Integer.valueOf(2), source.getSource());
        assertEquals(Integer.valueOf(2), target.getTarget());
    }
}
