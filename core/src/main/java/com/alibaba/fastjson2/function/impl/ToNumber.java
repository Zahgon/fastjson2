package com.alibaba.fastjson2.function.impl;

import com.alibaba.fastjson2.JSONException;
import java.util.function.Function;

public final class ToNumber implements Function {

    final Number defaultValue;

    public ToNumber(Number defaultValue) {
        this.defaultValue = defaultValue;
    }

    @Override
    public Object apply(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
