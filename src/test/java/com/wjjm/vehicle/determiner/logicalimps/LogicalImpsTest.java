package com.wjjm.vehicle.determiner.logicalimps;

import com.wjjm.vehicle.determiner.Determine;
import com.wjjm.vehicle.determiner.Source;
import com.wjjm.vehicle.determiner.TestDetermines;

import org.junit.Test;

import static org.junit.Assert.*;

public class LogicalImpsTest {

    private static final Source<Integer> SOURCE = new Source<>(0);

    private static Determine<Integer> t() {
        return TestDetermines.fixed(true);
    }

    private static Determine<Integer> f() {
        return TestDetermines.fixed(false);
    }

    @Test
    public void testAnd() {
        assertTrue(new AndLogical<Integer>().logical(SOURCE, t(), t()));
        assertFalse(new AndLogical<Integer>().logical(SOURCE, t(), f()));
        assertFalse(new AndLogical<Integer>().logical(SOURCE, f(), f()));
    }

    @Test
    public void testAndEmptyIsTrue() {
        assertTrue(new AndLogical<Integer>().logical(SOURCE));
    }

    @Test
    public void testOr() {
        assertTrue(new OrLogical<Integer>().logical(SOURCE, t(), t()));
        assertTrue(new OrLogical<Integer>().logical(SOURCE, t(), f()));
        assertFalse(new OrLogical<Integer>().logical(SOURCE, f(), f()));
    }

    @Test
    public void testOrEmptyIsFalse() {
        assertFalse(new OrLogical<Integer>().logical(SOURCE));
    }

    @Test
    public void testNot() {
        assertFalse(new NotLogical<Integer>().logical(SOURCE, t()));
        assertTrue(new NotLogical<Integer>().logical(SOURCE, f()));
    }

    @Test
    public void testNotEmptyIsFalse() {
        assertFalse(new NotLogical<Integer>().logical(SOURCE));
    }

    @Test
    public void testNotMultipleInputsIsFalse() {
        assertFalse(new NotLogical<Integer>().logical(SOURCE, t(), t()));
    }

    @Test
    public void testExclusiveOr() {
        assertTrue(new ExclusiveOrLogical<Integer>().logical(SOURCE, f(), t()));
        assertFalse(new ExclusiveOrLogical<Integer>().logical(SOURCE, t(), t()));
        assertFalse(new ExclusiveOrLogical<Integer>().logical(SOURCE, f(), f()));
    }

    @Test
    public void testExclusiveOrOddParity() {
        assertTrue(new ExclusiveOrLogical<Integer>().logical(SOURCE, t(), f(), f()));
    }

    @Test
    public void testExclusiveOrEmptyIsFalse() {
        assertFalse(new ExclusiveOrLogical<Integer>().logical(SOURCE));
    }
}
