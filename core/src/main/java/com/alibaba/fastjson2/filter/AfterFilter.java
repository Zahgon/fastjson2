package com.alibaba.fastjson2.filter;

import com.alibaba.fastjson2.JSONWriter;

public abstract class AfterFilter implements Filter {

    private static final ThreadLocal<JSONWriter> writerLocal = new ThreadLocal<>();

    public void writeAfter(JSONWriter serializer, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void writeKeyValue(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void writeAfter(Object object);
}
