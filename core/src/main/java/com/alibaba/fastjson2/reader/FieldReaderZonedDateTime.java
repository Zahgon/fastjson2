package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.Locale;
import java.util.function.BiConsumer;
import static com.alibaba.fastjson2.util.DateUtils.DEFAULT_ZONE_ID;

public class FieldReaderZonedDateTime<T> extends FieldReaderDateTimeCodec<T> {

    FieldReaderZonedDateTime(String fieldName, Type fieldType, Class fieldClass, int ordinal, long features, String format, Locale locale, Object defaultValue, JSONSchema schema, Field field, Method method, BiConsumer<T, ZonedDateTime> function) {
        super(fieldName, fieldType, fieldClass, ordinal, features, format, locale, defaultValue, schema, method, field, function, ObjectReaderImplZonedDateTime.of(format, locale));
    }

    @Override
    public final void readFieldValue(JSONReader jsonReader, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void readFieldValueJSONB(JSONReader jsonReader, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void accept(T object, Date value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void accept(T object, Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void accept(T object, LocalDateTime ldt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object apply(Date value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object apply(Instant value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object apply(ZonedDateTime zdt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object apply(long millis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object apply(LocalDateTime ldt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void acceptNull(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(T object, long milli) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void accept(T object, ZonedDateTime zdt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
