package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Locale;
import static com.alibaba.fastjson2.JSONWriter.*;
import static com.alibaba.fastjson2.JSONWriter.Feature.WriteLongAsString;
import static com.alibaba.fastjson2.JSONWriter.Feature.WriteNonStringValueAsString;

final class FieldWriterInt64Value<T> extends FieldWriter<T> {

    final boolean browserCompatible;

    FieldWriterInt64Value(String name, int ordinal, long features, String format, Locale locale, String label, Type fieldType, Class fieldClass, Field field, Method method, Object function) {
        super(name, ordinal, features, format, locale, label, fieldType, fieldClass, field, method, function);
        browserCompatible = (features & Feature.BrowserCompatible.mask) != 0;
    }

    public Object getFieldValue(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getFieldValueLong(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeValue(JSONWriter jsonWriter, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean write(JSONWriter jsonWriter, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //public final void writeInt64(JSONWriter jsonWriter, long value) {
    public final void writeInt64(JSONWriter jsonWriter, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
