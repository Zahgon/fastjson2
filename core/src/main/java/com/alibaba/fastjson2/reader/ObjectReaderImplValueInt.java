package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Type;
import java.util.function.IntFunction;

public class ObjectReaderImplValueInt<T> implements ObjectReader<T> {

    final long features;

    final IntFunction<T> function;

    final JSONSchema schema;

    public ObjectReaderImplValueInt(Class<T> objectClass, long features, JSONSchema schema, IntFunction<T> function) {
        this.features = features;
        this.schema = schema;
        this.function = function;
    }

    @Override
    public T readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReaderImplValueInt<T> of(Class<T> objectClass, IntFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReaderImplValueInt<T> of(Class<T> objectClass, long features, JSONSchema schema, IntFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
