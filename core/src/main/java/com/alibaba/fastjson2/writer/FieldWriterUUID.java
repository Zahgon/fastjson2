package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Function;

final class FieldWriterUUID<T> extends FieldWriterObjectFinal<T> {

    FieldWriterUUID(String name, int ordinal, long features, String format, Locale locale, String label, Field field, Method method, Function function) {
        super(name, ordinal, features, format, locale, label, UUID.class, UUID.class, field, method, function);
    }

    @Override
    public Object getFieldValue(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean write(JSONWriter jsonWriter, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
