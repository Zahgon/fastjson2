package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSON;
import java.lang.reflect.Type;

public class MultiType implements Type {

    private final Type[] types;

    public MultiType(Type... types) {
        this.types = types;
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getType(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
