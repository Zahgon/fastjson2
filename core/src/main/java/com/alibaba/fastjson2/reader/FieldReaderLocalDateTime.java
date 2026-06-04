package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.DateUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.Locale;
import java.util.function.BiConsumer;

public final class FieldReaderLocalDateTime<T> extends FieldReaderDateTimeCodec<T> {

    FieldReaderLocalDateTime(String fieldName, Type fieldType, Class fieldClass, int ordinal, long features, String format, Locale locale, Object defaultValue, JSONSchema schema, Field field, Method method, BiConsumer<T, ZonedDateTime> function) {
        super(fieldName, fieldType, fieldClass, ordinal, features, format, locale, defaultValue, schema, method, field, function, format != null ? new ObjectReaderImplLocalDateTime(format, locale) : ObjectReaderImplLocalDateTime.INSTANCE);
    }

    public boolean supportAcceptType(Class valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readFieldValue(JSONReader jsonReader, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(Object object, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void accept(Object object, Date value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void acceptNull(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void accept(Object object, Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void accept(Object object, ZonedDateTime zdt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object apply(Date value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object apply(Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object apply(ZonedDateTime zdt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object apply(LocalDateTime ldt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object apply(long millis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accept(Object object, LocalDateTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
