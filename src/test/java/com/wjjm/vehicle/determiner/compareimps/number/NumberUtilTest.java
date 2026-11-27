package com.wjjm.vehicle.determiner.compareimps.number;

import org.junit.Test;

import java.math.BigDecimal;
import java.math.BigInteger;

import static org.junit.Assert.*;

public class NumberUtilTest {

    @Test
    public void testEqualIntegers() {
        assertEquals(0, NumberUtil.compare(5, 5));
    }

    @Test
    public void testEqualDoubles() {
        assertEquals(0, NumberUtil.compare(1.5, 1.5));
    }

    @Test
    public void testLongPrecisionBeyondDouble() {
        // 9007199254740993 与 9007199254740992 转 double 后相同,精确比较必须能区分
        assertTrue(NumberUtil.compare(9007199254740993L, 9007199254740992L) > 0);
    }

    @Test
    public void testLongVsDoubleSameValue() {
        assertEquals(0, NumberUtil.compare(10000000000L, 1.0E10));
    }

    @Test
    public void testMixedTypesEqual() {
        assertEquals(0, NumberUtil.compare(5, 5.0));
        assertEquals(0, NumberUtil.compare(5L, 5.0f));
        assertEquals(0, NumberUtil.compare((byte) 3, 3));
    }

    @Test
    public void testFloatVsDoubleDecimalEqual() {
        // 按十进制数值比较,0.1f 与 0.1 视为相等
        assertEquals(0, NumberUtil.compare(0.1f, 0.1));
    }

    @Test
    public void testDistinctDoublesNotEqual() {
        assertTrue(NumberUtil.compare(0.1, 0.30000000000000004) != 0);
    }

    @Test
    public void testNanEqualsNan() {
        assertEquals(0, NumberUtil.compare(Double.NaN, Double.NaN));
        assertEquals(0, NumberUtil.compare(Double.NaN, Float.NaN));
    }

    @Test
    public void testNanGreaterThanAny() {
        assertTrue(NumberUtil.compare(Double.NaN, Double.MAX_VALUE) > 0);
        assertTrue(NumberUtil.compare(5, Double.NaN) < 0);
    }

    @Test
    public void testPositiveInfinity() {
        assertEquals(0, NumberUtil.compare(Double.POSITIVE_INFINITY, Float.POSITIVE_INFINITY));
        assertTrue(NumberUtil.compare(Double.POSITIVE_INFINITY, 5) > 0);
        assertTrue(NumberUtil.compare(Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY) > 0);
    }

    @Test
    public void testNegativeInfinity() {
        assertTrue(NumberUtil.compare(Double.NEGATIVE_INFINITY, 5) < 0);
        assertTrue(NumberUtil.compare(Double.NEGATIVE_INFINITY, Double.NaN) < 0);
    }

    @Test
    public void testNegativeOrdering() {
        assertTrue(NumberUtil.compare(-5, 5) < 0);
        assertTrue(NumberUtil.compare(-5.5, -5.4) < 0);
    }

    @Test
    public void testBigInteger() {
        assertEquals(0, NumberUtil.compare(new BigInteger("123456789012345678901234567890"),
                new BigDecimal("123456789012345678901234567890")));
    }

    @Test
    public void testBigDecimalScaleIgnored() {
        assertEquals(0, NumberUtil.compare(new BigDecimal("0.1000"), 0.1));
    }
}
