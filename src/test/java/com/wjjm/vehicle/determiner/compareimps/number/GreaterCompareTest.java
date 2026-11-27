package com.wjjm.vehicle.determiner.compareimps.number;

import com.wjjm.vehicle.determiner.Source;
import com.wjjm.vehicle.determiner.Target;

import org.junit.Test;

import static org.junit.Assert.*;

public class GreaterCompareTest {

    private static boolean greater(Number source, Number target) {
        return new GreaterCompare(new Target<>(target)).compare(new Source<>(source));
    }

    @Test
    public void testGreater() {
        assertTrue(greater(6, 5));
    }

    @Test
    public void testEqualNotGreater() {
        assertFalse(greater(5, 5));
    }

    @Test
    public void testLess() {
        assertFalse(greater(4, 5));
    }

    @Test
    public void testInfinity() {
        assertTrue(greater(Double.POSITIVE_INFINITY, 5));
        assertFalse(greater(5, Double.POSITIVE_INFINITY));
    }

    @Test
    public void testNan() {
        assertTrue(greater(Double.NaN, 5));
        assertFalse(greater(Double.NaN, Double.NaN));
    }

    @Test
    public void testLongPrecision() {
        assertTrue(greater(9007199254740993L, 9007199254740992L));
    }
}
