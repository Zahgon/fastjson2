package com.alibaba.fastjson2.filter;

import com.alibaba.fastjson2.JSONWriter;

public abstract class BeforeFilter implements Filter {

    private static final ThreadLocal<JSONWriter> serializerLocal = new ThreadLocal<>();

    public void writeBefore(JSONWriter serializer, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void writeKeyValue(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void writeBefore(Object object);
}
