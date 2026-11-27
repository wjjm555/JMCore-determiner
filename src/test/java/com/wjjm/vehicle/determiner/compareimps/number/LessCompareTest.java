package com.wjjm.vehicle.determiner.compareimps.number;

import com.wjjm.vehicle.determiner.Source;
import com.wjjm.vehicle.determiner.Target;

import org.junit.Test;

import static org.junit.Assert.*;

public class LessCompareTest {

    private static boolean less(Number source, Number target) {
        return new LessCompare(new Target<>(target)).compare(new Source<>(source));
    }

    @Test
    public void testLess() {
        assertTrue(less(4, 5));
    }

    @Test
    public void testEqualNotLess() {
        assertFalse(less(5, 5));
    }

    @Test
    public void testGreater() {
        assertFalse(less(6, 5));
    }

    @Test
    public void testInfinity() {
        assertTrue(less(Double.NEGATIVE_INFINITY, 5));
        assertFalse(less(5, Double.NEGATIVE_INFINITY));
    }

    @Test
    public void testNan() {
        assertTrue(less(5, Double.NaN));
        assertFalse(less(Double.NaN, Double.NaN));
    }
}
