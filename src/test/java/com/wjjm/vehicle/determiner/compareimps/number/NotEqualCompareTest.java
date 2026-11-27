package com.wjjm.vehicle.determiner.compareimps.number;

import com.wjjm.vehicle.determiner.Source;
import com.wjjm.vehicle.determiner.Target;

import org.junit.Test;

import static org.junit.Assert.*;

public class NotEqualCompareTest {

    private static boolean notEqual(Number source, Number target) {
        return new NotEqualCompare(new Target<>(target)).compare(new Source<>(source));
    }

    @Test
    public void testNotEqual() {
        assertTrue(notEqual(5, 6));
    }

    @Test
    public void testEqual() {
        assertFalse(notEqual(5, 5));
    }

    @Test
    public void testNanEqualsNan() {
        assertFalse(notEqual(Double.NaN, Double.NaN));
    }

    @Test
    public void testLongPrecision() {
        assertTrue(notEqual(9007199254740993L, 9007199254740992L));
    }
}
