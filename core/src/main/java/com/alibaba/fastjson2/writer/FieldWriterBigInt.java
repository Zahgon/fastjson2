package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.Locale;
import java.util.function.Function;
import static com.alibaba.fastjson2.JSONWriter.*;

final class FieldWriterBigInt<T> extends FieldWriter<T> {

    FieldWriterBigInt(String fieldName, int ordinal, long features, String format, Locale locale, String label, Field field, Method method, Function<T, BigInteger> function) {
        super(fieldName, ordinal, features, format, locale, label, BigInteger.class, BigInteger.class, field, method, function);
    }

    @Override
    public Object getFieldValue(T object) {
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
}
