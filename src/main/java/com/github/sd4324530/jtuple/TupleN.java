package com.github.sd4324530.jtuple;

import static java.util.Objects.requireNonNull;

/**
 * 表示有N个元素的元组类型
 * 可迭代
 * 不可变，线程安全
 *
 * @author peiyu
 */
public final class TupleN extends Tuple {

    private TupleN(final Object... args) {
        super(args);
    }

    /**
     * 反转元组
     *
     * @return 反转后的元组
     */
    @Override
    public TupleN reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 从一个数组生成一个元组
     *
     * @param args 数组
     * @return 元组
     * @see Tuples#tuple(Object...)
     */
    public static TupleN with(final Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
