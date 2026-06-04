package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;

class ObjectReaderImplInt64 extends ObjectReaderPrimitive<Long> {

    static final ObjectReaderImplInt64 INSTANCE = new ObjectReaderImplInt64();

    ObjectReaderImplInt64() {
        super(Long.class);
    }

    @Override
    public Long readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
