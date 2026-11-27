package com.wjjm.vehicle.determiner.compareimps.number;

import com.wjjm.vehicle.determiner.Source;
import com.wjjm.vehicle.determiner.Target;

import org.junit.Test;

import static org.junit.Assert.*;

public class EqualCompareTest {

    private static boolean equal(Number source, Number target) {
        return new EqualCompare(new Target<>(target)).compare(new Source<>(source));
    }

    @Test
    public void testEqual() {
        assertTrue(equal(5, 5));
    }

    @Test
    public void testNotEqual() {
        assertFalse(equal(5, 6));
    }

    @Test
    public void testLongPrecisionBeyondDouble() {
        assertFalse(equal(9007199254740993L, 9007199254740992L));
    }

    @Test
    public void testNanEqualsNan() {
        assertTrue(equal(Double.NaN, Double.NaN));
    }

    @Test
    public void testFloatVsDoubleDecimalEqual() {
        assertTrue(equal(0.1f, 0.1));
    }

    @Test
    public void testLongVsDouble() {
        assertTrue(equal(10000000000L, 1.0E10));
    }

    @Test
    public void testInfinity() {
        assertTrue(equal(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY));
        assertFalse(equal(Double.POSITIVE_INFINITY, 5));
    }
}
