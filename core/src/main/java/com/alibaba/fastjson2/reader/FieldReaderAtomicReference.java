package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.*;
import java.util.concurrent.atomic.AtomicReference;

public class FieldReaderAtomicReference<T> extends FieldReader<T> {

    final Type referenceType;

    public FieldReaderAtomicReference(String fieldName, Type fieldType, Class fieldClass, int ordinal, long features, String format, JSONSchema schema, Method method, Field field) {
        super(fieldName, fieldType, fieldClass, ordinal, features, format, null, null, schema, method, field);
        Type referenceType = null;
        if (fieldType instanceof ParameterizedType) {
            ParameterizedType paramType = (ParameterizedType) fieldType;
            Type[] arguments = paramType.getActualTypeArguments();
            if (arguments.length == 1) {
                referenceType = arguments[0];
            }
        }
        this.referenceType = referenceType;
    }

    @Override
    public void readFieldValue(JSONReader jsonReader, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object readFieldValue(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(T object, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
