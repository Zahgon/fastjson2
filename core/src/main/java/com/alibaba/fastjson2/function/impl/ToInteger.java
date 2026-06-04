package com.alibaba.fastjson2.function.impl;

import com.alibaba.fastjson2.JSONException;
import java.util.function.Function;

public class ToInteger implements Function {

    final Integer defaultValue;

    public ToInteger(Integer defaultValue) {
        this.defaultValue = defaultValue;
    }

    @Override
    public Object apply(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
