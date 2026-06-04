package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import java.util.Collection;

public final class ObjectReaderImplStringArray extends ObjectReaderPrimitive {

    static final ObjectReaderImplStringArray INSTANCE = new ObjectReaderImplStringArray();

    public static final long HASH_TYPE = Fnv.hashCode64("[String");

    ObjectReaderImplStringArray() {
        super(Long[].class);
    }

    @Override
    public Object createInstance(Collection collection, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
