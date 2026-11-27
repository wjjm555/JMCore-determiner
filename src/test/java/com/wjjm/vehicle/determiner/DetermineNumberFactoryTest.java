package com.wjjm.vehicle.determiner;

import com.wjjm.vehicle.determiner.DetermineFactory.DetermineBuilder;
import com.wjjm.vehicle.determiner.exceptions.DetermineCreateException;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static com.wjjm.vehicle.determiner.DetermineFactory.*;
import static org.junit.Assert.*;

public class DetermineNumberFactoryTest {

    private static Source<Number> src(Number value) {
        return new Source<>(value);
    }

    private static List<Boolean> collect() {
        return new ArrayList<>();
    }

    private static Determine<Number> buildCompare(int compareType, Number target) {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        builder.compare(compareType, target);
        return builder.build();
    }

    @Test
    public void testSingleton() {
        assertSame(DetermineNumberFactory.getInstance(), DetermineNumberFactory.getInstance());
    }

    @Test
    public void testCreateBuilderReturnsNewInstance() {
        DetermineNumberFactory factory = DetermineNumberFactory.getInstance();
        assertNotSame(factory.createBuilder(), factory.createBuilder());
    }

    @Test
    public void testCompareEqual() {
        Determine<Number> determine = buildCompare(Equal, 5);
        assertTrue(determine.determine(src(5)));
        assertFalse(determine.determine(src(6)));
    }

    @Test
    public void testAllCompareTypes() {
        Determine<Number> greater = buildCompare(Greater, 5);
        assertTrue(greater.determine(src(6)));
        assertFalse(greater.determine(src(5)));

        Determine<Number> less = buildCompare(Less, 5);
        assertTrue(less.determine(src(4)));
        assertFalse(less.determine(src(5)));

        Determine<Number> notEqual = buildCompare(NotEqual, 5);
        assertTrue(notEqual.determine(src(6)));
        assertFalse(notEqual.determine(src(5)));

        Determine<Number> greaterEqual = buildCompare(GreaterEqual, 5);
        assertTrue(greaterEqual.determine(src(5)));
        assertFalse(greaterEqual.determine(src(4)));

        Determine<Number> lessEqual = buildCompare(LessEqual, 5);
        assertTrue(lessEqual.determine(src(5)));
        assertFalse(lessEqual.determine(src(6)));
    }

    @Test
    public void testLogicalAnd() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        DetermineID id1 = builder.compare(Equal, 5);
        DetermineID id2 = builder.compare(Less, 10);
        builder.logical(And, id1, id2);
        Determine<Number> determine = builder.build();
        assertTrue(determine.determine(src(5)));
        assertFalse(determine.determine(src(15)));
    }

    @Test
    public void testLogicalOr() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        DetermineID id1 = builder.compare(Equal, 5);
        DetermineID id2 = builder.compare(Equal, 6);
        builder.logical(Or, id1, id2);
        Determine<Number> determine = builder.build();
        assertTrue(determine.determine(src(5)));
        assertTrue(determine.determine(src(6)));
        assertFalse(determine.determine(src(7)));
    }

    @Test
    public void testLogicalNot() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        DetermineID id = builder.compare(Equal, 5);
        builder.logical(Not, id);
        Determine<Number> determine = builder.build();
        assertFalse(determine.determine(src(5)));
        assertTrue(determine.determine(src(6)));
    }

    @Test
    public void testLogicalExclusiveOr() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        DetermineID id1 = builder.compare(Equal, 5);
        DetermineID id2 = builder.compare(Less, 10);
        builder.logical(ExclusiveOr, id1, id2);
        Determine<Number> determine = builder.build();
        assertFalse(determine.determine(src(5))); // true ^ true
        assertTrue(determine.determine(src(3)));  // false ^ true
        assertFalse(determine.determine(src(15))); // false ^ false
    }

    @Test
    public void testNestedLogical() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        DetermineID eq5 = builder.compare(Equal, 5);
        DetermineID eq6 = builder.compare(Equal, 6);
        DetermineID or = builder.logical(Or, eq5, eq6);
        DetermineID gt10 = builder.compare(Greater, 10);
        DetermineID not = builder.logical(Not, gt10);
        builder.logical(And, or, not);
        Determine<Number> determine = builder.build();
        assertTrue(determine.determine(src(5)));
        assertFalse(determine.determine(src(12)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUnknownLogicalTypeThrows() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        DetermineID id = builder.compare(Equal, 5);
        builder.logical(999, id);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUnknownCompareTypeThrows() {
        DetermineNumberFactory.getInstance().createBuilder().compare(999, 5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testLogicalEmptyIdsThrows() {
        DetermineNumberFactory.getInstance().createBuilder().logical(And);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testLogicalNullIdsThrows() {
        DetermineNumberFactory.getInstance().createBuilder().logical(And, (DetermineID[]) null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNotWithTwoIdsThrows() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        DetermineID id1 = builder.compare(Equal, 5);
        DetermineID id2 = builder.compare(Equal, 6);
        builder.logical(Not, id1, id2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConsumedIdReuseThrows() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        DetermineID id1 = builder.compare(Equal, 5);
        DetermineID id2 = builder.compare(Equal, 6);
        builder.logical(Or, id1, id2);
        builder.logical(And, id1, id2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDuplicateIdInSameCallThrows() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        DetermineID id = builder.compare(Equal, 5);
        builder.logical(And, id, id);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullIdElementThrows() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        DetermineID id = builder.compare(Equal, 5);
        builder.logical(And, id, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUnknownIdThrows() {
        DetermineNumberFactory.getInstance().createBuilder().logical(And, new DetermineID(42));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCompareNullTargetThrows() {
        DetermineNumberFactory.getInstance().createBuilder().compare(Equal, (Target<Number>) null);
    }

    @Test(expected = DetermineCreateException.class)
    public void testBuildMultipleRootsThrows() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        builder.compare(Equal, 5);
        builder.compare(Equal, 6);
        builder.build();
    }

    @Test(expected = DetermineCreateException.class)
    public void testBuildEmptyThrows() {
        DetermineNumberFactory.getInstance().createBuilder().build();
    }

    @Test
    public void testBuildRetryAfterFailure() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        DetermineID id1 = builder.compare(Equal, 5);
        DetermineID id2 = builder.compare(Equal, 6);
        try {
            builder.build();
            fail("build with multiple roots should throw");
        } catch (DetermineCreateException ignored) {
        }
        builder.logical(And, id1, id2);
        Determine<Number> determine = builder.build();
        assertFalse(determine.determine(src(5)));
    }

    @Test
    public void testBuilderReusableAfterBuild() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        builder.compare(Equal, 5);
        Determine<Number> first = builder.build();
        builder.compare(Equal, 6);
        Determine<Number> second = builder.build();
        assertTrue(first.determine(src(5)));
        assertFalse(first.determine(src(6)));
        assertTrue(second.determine(src(6)));
    }

    @Test
    public void testListenerFiresOnSourceChange() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        builder.compare(Equal, 5);
        Determine<Number> determine = builder.build();
        Source<Number> source = src(4);
        List<Boolean> collect = collect();
        determine.bindSource(source);
        determine.setDetermineListener(collect::add);
        assertTrue(collect.isEmpty());
        source.setSource(5);
        assertEquals(1, collect.size());
        assertTrue(collect.get(0));
    }

    @Test
    public void testListenerFiresOnTargetChange() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        Target<Number> target = new Target<>(5);
        builder.compare(Equal, target);
        Determine<Number> determine = builder.build();
        List<Boolean> collect = collect();
        determine.bindSource(src(5));
        determine.setDetermineListener(collect::add);
        target.setTarget(6);
        assertEquals(1, collect.size());
        assertFalse(collect.get(0));
    }

    @Test
    public void testListenerCombinedResultOnTargetChange() {
        DetermineBuilder<Number> builder = DetermineNumberFactory.getInstance().createBuilder();
        Target<Number> target1 = new Target<>(5);
        Target<Number> target2 = new Target<>(10);
        DetermineID id1 = builder.compare(Equal, target1);
        DetermineID id2 = builder.compare(Less, target2);
        builder.logical(And, id1, id2);
        Determine<Number> determine = builder.build();
        List<Boolean> collect = collect();
        determine.bindSource(src(5));
        determine.setDetermineListener(collect::add);
        target1.setTarget(9);
        assertEquals(1, collect.size());
        assertFalse(collect.get(0)); // 5==9 false && 5<10 true -> false
    }

    @Test
    public void testNanThroughFactory() {
        Determine<Number> determine = buildCompare(Equal, Double.NaN);
        assertTrue(determine.determine(src(Double.NaN)));
        assertFalse(determine.determine(src(1)));
    }

    @Test
    public void testLongPrecisionThroughFactory() {
        Determine<Number> determine = buildCompare(Equal, 9007199254740992L);
        assertFalse(determine.determine(src(9007199254740993L)));
        assertTrue(determine.determine(src(9007199254740992L)));
    }
}
