package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.codec.DateTimeCodec;
import java.lang.reflect.Type;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

final class ObjectWriterImplOffsetDateTime extends DateTimeCodec implements ObjectWriter {

    static final ObjectWriterImplOffsetDateTime INSTANCE = new ObjectWriterImplOffsetDateTime(null, null);

    private ObjectWriterImplOffsetDateTime(String format, Locale locale) {
        super(format, locale);
    }

    public static ObjectWriterImplOffsetDateTime of(String format, Locale locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeArrayMappingJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
