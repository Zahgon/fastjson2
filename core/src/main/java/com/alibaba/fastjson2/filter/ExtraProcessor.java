package com.alibaba.fastjson2.filter;

import java.lang.reflect.Type;

public interface ExtraProcessor extends Filter {

    default Type getType(String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void processExtra(Object object, String key, Object value);
}
