package com.wjjm.vehicle.determiner;

/**
 * 测试辅助:固定返回值的 Determine
 */
public final class TestDetermines {

    private TestDetermines() {
    }

    public static <I> Determine<I> fixed(final boolean result) {
        return new Determine<I>() {
            @Override
            public boolean determine() {
                return result;
            }

            @Override
            public void transmissionListener() {
            }
        };
    }
}
