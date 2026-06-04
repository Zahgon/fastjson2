package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Locale;
import static com.alibaba.fastjson2.JSONWriter.*;

class FieldWriterInt32<T> extends FieldWriter<T> {

    final boolean toString;

    FieldWriterInt32(String name, int ordinal, long features, String format, Locale locale, String label, Type fieldType, Class fieldClass, Field field, Method method, Object function) {
        super(name, ordinal, features, format, locale, label, fieldType, fieldClass, field, method, function);
        toString = (features & MASK_WRITE_NON_STRING_VALUE_AS_STRING) != 0 || "string".equals(format);
    }

    @Override
    public Object getFieldValue(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFieldValueInt(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt32(JSONWriter jsonWriter, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean write(JSONWriter jsonWriter, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeValue(JSONWriter jsonWriter, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjectWriter getObjectWriter(JSONWriter jsonWriter, Class valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
