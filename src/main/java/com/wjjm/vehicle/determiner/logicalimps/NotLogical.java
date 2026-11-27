package com.wjjm.vehicle.determiner.logicalimps;

import com.wjjm.vehicle.determiner.Determine;
import com.wjjm.vehicle.determiner.Logical;
import com.wjjm.vehicle.determiner.Source;

/**
 * 取反,输入必须恰好为 1 个(工厂层已校验,直接使用时输入不合法返回 false)
 */
public class NotLogical<I> extends Logical<I> {
    @Override
    public boolean logical(Source<I> source, Determine<I>... determines) {
        if (determines.length == 1) {
            return !determines[0].determine(source);
        }
        return false;
    }
}
