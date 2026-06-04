package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.function.Function;

final class ObjectReaderImplCharValueArray extends ObjectReaderPrimitive {

    static final ObjectReaderImplCharValueArray INSTANCE = new ObjectReaderImplCharValueArray(null);

    static final long TYPE_HASH = Fnv.hashCode64("[C");

    final Function<char[], Object> builder;

    public ObjectReaderImplCharValueArray(Function<char[], Object> builder) {
        super(char[].class);
        this.builder = builder;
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
