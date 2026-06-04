package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.ObjBoolConsumer;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Locale;

final class FieldReaderBoolValue<T> extends FieldReader<T> {

    public FieldReaderBoolValue(String fieldName, int ordinal, long features, String format, Locale locale, Boolean defaultValue, JSONSchema schema, Method method, Field field, ObjBoolConsumer<T> function, String paramName, Parameter parameter) {
        super(fieldName, boolean.class, boolean.class, ordinal, features, format, locale, defaultValue, schema, method, field, function, paramName, parameter);
    }

    @Override
    public void accept(T object, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(T object, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readFieldValue(JSONReader jsonReader, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object readFieldValue(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
