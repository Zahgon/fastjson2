package com.alibaba.fastjson2.reader;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public interface ValueConsumer {

    default void accept(byte[] bytes, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void acceptNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void accept(boolean val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void accept(int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void accept(long val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void accept(Number val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void accept(String val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void accept(Map object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void accept(List array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
