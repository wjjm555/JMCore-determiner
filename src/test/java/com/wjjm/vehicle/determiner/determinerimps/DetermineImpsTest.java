package com.wjjm.vehicle.determiner.determinerimps;

import com.wjjm.vehicle.determiner.Compare;
import com.wjjm.vehicle.determiner.Determine;
import com.wjjm.vehicle.determiner.Source;
import com.wjjm.vehicle.determiner.Target;
import com.wjjm.vehicle.determiner.TestDetermines;
import com.wjjm.vehicle.determiner.compareimps.number.EqualCompare;
import com.wjjm.vehicle.determiner.logicalimps.AndLogical;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class DetermineImpsTest {

    private static Source<Number> src(Number value) {
        return new Source<>(value);
    }

    @Test
    public void testEqualDetermine() {
        assertTrue(new EqualDetermine(new Target<>(5)).determine(src(5)));
        assertFalse(new EqualDetermine(new Target<>(5)).determine(src(6)));
    }

    @Test
    public void testNotEqualDetermine() {
        assertTrue(new NotEqualDetermine(new Target<>(5)).determine(src(6)));
        assertFalse(new NotEqualDetermine(new Target<>(5)).determine(src(5)));
    }

    @Test
    public void testGreaterDetermine() {
        assertTrue(new GreaterDetermine(new Target<>(5)).determine(src(6)));
        assertFalse(new GreaterDetermine(new Target<>(5)).determine(src(5)));
    }

    @Test
    public void testGreaterOrEqualDetermine() {
        assertTrue(new GreaterOrEqualDetermine(new Target<>(5)).determine(src(5)));
        assertTrue(new GreaterOrEqualDetermine(new Target<>(5)).determine(src(6)));
        assertFalse(new GreaterOrEqualDetermine(new Target<>(5)).determine(src(4)));
    }

    @Test
    public void testLessDetermine() {
        assertTrue(new LessDetermine(new Target<>(5)).determine(src(4)));
        assertFalse(new LessDetermine(new Target<>(5)).determine(src(5)));
    }

    @Test
    public void testLessOrEqualDetermine() {
        assertTrue(new LessOrEqualDetermine(new Target<>(5)).determine(src(5)));
        assertTrue(new LessOrEqualDetermine(new Target<>(5)).determine(src(4)));
        assertFalse(new LessOrEqualDetermine(new Target<>(5)).determine(src(6)));
    }

    @Test
    public void testCompareDetermineTransmissionListener() {
        Target<Number> target = new Target<>(5);
        CompareDetermine<Number> determine = new CompareDetermine<>(new EqualCompare(target));
        Source<Number> source = src(5);
        List<Boolean> collect = new ArrayList<>();
        determine.bindSource(source);
        determine.setDetermineListener(collect::add);
        target.setTarget(6);
        assertEquals(1, collect.size());
        assertFalse(collect.get(0));
    }

    @Test
    public void testLogicalDetermineDirect() {
        Determine<Number> and = new LogicalDetermine<>(new AndLogical<>(),
                TestDetermines.<Number>fixed(true), TestDetermines.<Number>fixed(false));
        assertFalse(and.determine(src(0)));
    }

    private static class CompareDetermine<I> extends com.wjjm.vehicle.determiner.Determine<I> {

        private final Compare<I> compare;

        CompareDetermine(Compare<I> compare) {
            this.compare = compare;
        }

        @Override
        public boolean determine() {
            return compare.compare(getSource());
        }

        @Override
        public void transmissionListener() {
            compare.target().setListener(() -> {
                if (getDetermineListener() != null) {
                    getDetermineListener().onDetermine(determine());
                }
            });
        }
    }
}
