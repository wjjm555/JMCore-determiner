package com.wjjm.vehicle.determiner.compareimps.number;

import java.math.BigDecimal;

/**
 * Number 精确比较工具
 * <p>
 * 非 NaN/Infinity 时使用 BigDecimal 按十进制数值精确比较（避免 long > 2^53 转 double 的精度丢失）;
 * NaN 与 NaN 相等且大于任何数;±Infinity 正常参与比较
 */
final class NumberUtil {

    private NumberUtil() {
    }

    /**
     * @return 0 相等,正数 a > b,负数 a < b
     */
    static int compare(Number a, Number b) {
        boolean aNaN = isNaN(a);
        boolean bNaN = isNaN(b);
        if (aNaN || bNaN) {
            if (aNaN && bNaN) return 0;
            return aNaN ? 1 : -1;
        }

        if (isInfinite(a) || isInfinite(b)) {
            return Double.compare(a.doubleValue(), b.doubleValue());
        }

        try {
            return new BigDecimal(a.toString()).compareTo(new BigDecimal(b.toString()));
        } catch (NumberFormatException e) {
            //自定义 Number 子类的 toString 非十进制数字时,回退为 double 近似比较
            return Double.compare(a.doubleValue(), b.doubleValue());
        }
    }

    private static boolean isNaN(Number n) {
        return (n instanceof Float && ((Float) n).isNaN())
                || (n instanceof Double && ((Double) n).isNaN());
    }

    private static boolean isInfinite(Number n) {
        return (n instanceof Float && ((Float) n).isInfinite())
                || (n instanceof Double && ((Double) n).isInfinite());
    }
}
