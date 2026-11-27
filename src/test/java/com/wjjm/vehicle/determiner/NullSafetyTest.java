package com.wjjm.vehicle.determiner;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.fail;

import com.wjjm.vehicle.determiner.compareimps.number.EqualCompare;
import com.wjjm.vehicle.determiner.determinerimps.CompareDetermine;
import com.wjjm.vehicle.determiner.determinerimps.LogicalDetermine;
import com.wjjm.vehicle.determiner.logicalimps.AndLogical;

import org.junit.Test;

public class NullSafetyTest {

    private static class FixedDetermine extends Determine<Number> {
        @Override
        public boolean determine() {
            return true;
        }

        @Override
        public void transmissionListener() {
        }
    }

    @Test
    public void compareDetermine_withoutSource_returnsFalse() {
        CompareDetermine<Number> determine = new CompareDetermine<>(new EqualCompare(new Target<>(1)));
        assertFalse(determine.determine());
    }

    @Test
    public void numberCompare_withNullSource_returnsFalse() {
        EqualCompare compare = new EqualCompare(new Target<>(1));
        assertFalse(compare.compare(null));
    }

    @Test
    public void source_setNull_throwsIAE() {
        Source<Number> source = new Source<>(1);
        try {
            source.setSource(null);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
        }
    }

    @Test
    public void sourceConstructor_null_throwsIAE() {
        try {
            new Source<>(null);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
        }
    }

    @Test
    public void determine_nullSource_throwsIAE() {
        try {
            new FixedDetermine().determine(null);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
        }
    }

    @Test
    public void compareDetermine_nullCompare_throwsIAE() {
        try {
            new CompareDetermine<>(null);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
        }
    }

    @Test
    public void logicalDetermine_nullLogical_throwsIAE() {
        try {
            new LogicalDetermine<>(null, new FixedDetermine());
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
        }
    }

    @Test
    public void factory_compare_nullNumber_throwsIAE() {
        try {
            DetermineNumberFactory.getInstance().createBuilder().compare(DetermineFactory.Equal, (Number) null);
            fail("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
        }
    }

    @Test
    public void logicalDetermine_withChildren_logicalRunsWithoutSource() {
        LogicalDetermine<Number> determine = new LogicalDetermine<>(new AndLogical<>(), new FixedDetermine());
        //未绑定 source 时子判定返回自身结果,不应抛异常
        determine.determine();
    }
}
