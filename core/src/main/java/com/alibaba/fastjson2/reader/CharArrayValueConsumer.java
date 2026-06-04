package com.alibaba.fastjson2.reader;

public interface CharArrayValueConsumer<T> {

    default void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeRow(int row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void accept(int row, int column, char[] chars, int off, int len);

    default void afterRow(int row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void end() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
