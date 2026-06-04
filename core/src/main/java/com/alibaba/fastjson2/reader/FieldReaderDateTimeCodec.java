package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.IOUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.*;
import java.util.Date;
import java.util.Locale;
import java.util.function.BiConsumer;

abstract class FieldReaderDateTimeCodec<T> extends FieldReader<T> {

    final ObjectReader dateReader;

    final boolean formatUnixTime;

    final boolean formatMillis;

    public FieldReaderDateTimeCodec(String fieldName, Type fieldType, Class fieldClass, int ordinal, long features, String format, Locale locale, Object defaultValue, JSONSchema schema, Method method, Field field, BiConsumer function, ObjectReader dateReader) {
        super(fieldName, fieldType, fieldClass, ordinal, features, format, locale, defaultValue, schema, method, field, function, null, null);
        this.dateReader = dateReader;
        boolean formatUnixTime = false, formatMillis = false, hasDay = false, hasHour = false;
        if (format != null) {
            switch(format) {
                case "unixtime":
                    formatUnixTime = true;
                    break;
                case "millis":
                    formatMillis = true;
                    break;
                default:
                    break;
            }
        }
        this.formatUnixTime = formatUnixTime;
        this.formatMillis = formatMillis;
    }

    @Override
    public final Object readFieldValue(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final ObjectReader getObjectReader(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ObjectReader getObjectReader(JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void accept(T object, Date value);

    protected abstract void acceptNull(T object);

    protected abstract void accept(T object, Instant value);

    protected abstract void accept(T object, LocalDateTime ldt);

    protected abstract void accept(T object, ZonedDateTime zdt);

    protected abstract Object apply(Date value);

    protected abstract Object apply(Instant value);

    protected abstract Object apply(ZonedDateTime zdt);

    protected abstract Object apply(LocalDateTime zdt);

    protected abstract Object apply(long millis);

    @Override
    public void accept(T object, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean supportAcceptType(Class valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
