package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicLong;

final class ObjectWriterImplAtomicLong extends ObjectWriterPrimitiveImpl {

    static final ObjectWriterImplAtomicLong INSTANCE = new ObjectWriterImplAtomicLong(null);

    static final byte[] JSONB_TYPE_NAME_BYTES = JSONB.toBytes("AtomicLong");

    final Class defineClass;

    public ObjectWriterImplAtomicLong(Class defineClass) {
        this.defineClass = defineClass;
    }

    @Override
    public void writeJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
