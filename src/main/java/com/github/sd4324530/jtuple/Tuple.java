package com.github.sd4324530.jtuple;

import java.io.Serializable;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import static java.util.Objects.isNull;
import static java.util.Objects.requireNonNull;

/**
 * 元组类型
 * 用于表示多个不同类型的数据集合
 * 可迭代
 * 不可变，线程安全
 *
 * @author peiyu
 * @see Tuple2
 */
public abstract class Tuple implements Iterable<Object>, Serializable {

    private final List<Object> valueList;

    Tuple(final Object... objects) {
        //其实就是简单的数组，只是包装成List，方便使用List的api进行元素操作
        this.valueList = Arrays.asList(objects);
    }

    /**
     * 将元组转换成列表
     *
     * @return 转换得到的列表
     */
    public final List<Object> toList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 将元组转换成数组
     *
     * @return 转换得到的数组
     */
    public final Object[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 得到元组的大小
     *
     * @return 元组的大小
     */
    public final int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 获取元组中指定位置的元素
     *
     * @param pos 元组中的位置
     * @param <T> 元素类型
     * @return 对应元素
     */
    @SuppressWarnings("unchecked")
    public final <T> T get(final int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 判断元组中是否包含某元素
     *
     * @param value 需要判定的元素
     * @return 是否包含
     */
    public final boolean contains(final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Iterator<Object> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Spliterator<Object> spliterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 将元组转成流
     *
     * @return 流
     */
    public final Stream<Object> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 将元组转成并行流
     *
     * @return 流
     */
    public final Stream<Object> parallelStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 统计某个数据在元组当中出现的次数
     *
     * @param value 需要统计的数据
     * @return 出现的次数
     */
    public final long count(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 迭代元组
     *
     * @param action 迭代函数
     */
    @Override
    public final void forEach(final Consumer<? super Object> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 带序号迭代元组
     *
     * @param action 带序号的迭代函数
     */
    public final void forEachWithIndex(final BiConsumer<Integer, ? super Object> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 截取元组指定部分
     *
     * @param start 起始位置
     * @param end   终止位置
     * @return 截取得到的元组
     */
    public final Tuple subTuple(final int start, final int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 于其他元组合并成新元组
     *
     * @param tuples 需要合并的元组
     * @return 合并后的新元组
     */
    public final Tuple add(final Tuple... tuples) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 添加新的元素，由于元组是不可变的，所以此方法会返回一个新的元组对象
     *
     * @param objs 需要添加的元素
     * @return 新的元组
     */
    public final Tuple add(final Object... objs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 将元组里的元素重复指定次数
     *
     * @param times 重复次数
     * @return 得到的元组
     */
    public final Tuple repeat(final int times) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 比较2个元组是否相同
     * 元组里的所有位置上的元素都相同，即为元组相同
     *
     * @param obj 需要比较的元组
     * @return 比较结果
     */
    @Override
    public final boolean equals(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 得到元组的字符串，比如(123, 456)
     *
     * @return 元组的字符串
     */
    @Override
    public final String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 反转元组
     * 反转后元组大小不变，子类各自实现可以达到最好性能，也可以指定返回值类型，方便使用
     *
     * @return 反转后的元组
     */
    public abstract Tuple reverse();
}
