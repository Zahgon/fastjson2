package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Locale;
import static com.alibaba.fastjson2.JSONWriter.Feature;
import static com.alibaba.fastjson2.JSONWriter.MASK_IGNORE_ERROR_GETTER;

class FieldWriterInt8<T> extends FieldWriter<T> {

    FieldWriterInt8(String name, int ordinal, long features, String format, Locale locale, String label, Type fieldType, Class fieldClass, Field field, Method method, Object function) {
        super(name, ordinal, features, format, locale, label, fieldType, fieldClass, field, method, function);
    }

    public Object getFieldValue(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte getFieldValueByte(T object) {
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

    protected final boolean writeInt8(JSONWriter jsonWriter, byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
