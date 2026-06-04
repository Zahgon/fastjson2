package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;

final class ObjectWriterImplStringArray extends ObjectWriterPrimitiveImpl {

    static final byte[] TYPE_NAME_BYTES = JSONB.toBytes("[String");

    static final long JSONB_TYPE_HASH = Fnv.hashCode64("[String");

    static final ObjectWriterImplStringArray INSTANCE = new ObjectWriterImplStringArray();

    @Override
    public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
