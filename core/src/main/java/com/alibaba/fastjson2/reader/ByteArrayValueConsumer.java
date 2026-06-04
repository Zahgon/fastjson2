package com.alibaba.fastjson2.reader;

import java.nio.charset.Charset;

public interface ByteArrayValueConsumer {

    default void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void beforeRow(int row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void accept(int row, int column, byte[] bytes, int off, int len, Charset charset);

    default void afterRow(int row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void end() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
