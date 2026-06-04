package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.DateUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import static com.alibaba.fastjson2.JSONWriter.MASK_WRITE_MAP_NULL_VALUE;

class FieldWriterDate<T> extends FieldWriter<T> {

    protected DateTimeFormatter formatter;

    final boolean formatMillis;

    final boolean formatISO8601;

    final boolean formatyyyyMMdd8;

    final boolean formatyyyyMMddhhmmss14;

    final boolean formatyyyyMMddhhmmss19;

    final boolean formatUnixTime;

    protected ObjectWriter dateWriter;

    protected FieldWriterDate(String fieldName, int ordinal, long features, String format, Locale locale, String label, Type fieldType, Class fieldClass, Field field, Method method, Object function) {
        super(fieldName, ordinal, features, format, locale, label, fieldType, fieldClass, field, method, function);
        boolean formatMillis = false, formatISO8601 = false, formatUnixTime = false;
        boolean formatyyyyMMdd8 = false, formatyyyyMMddhhmmss14 = false, formatyyyyMMddhhmmss19 = false;
        if (format != null) {
            switch(format) {
                case "millis":
                    formatMillis = true;
                    break;
                case "iso8601":
                    formatISO8601 = true;
                    break;
                case "unixtime":
                    formatUnixTime = true;
                    break;
                case "yyyy-MM-dd HH:mm:ss":
                    formatyyyyMMddhhmmss19 = true;
                    break;
                case "yyyyMMdd":
                    formatyyyyMMdd8 = true;
                    break;
                case "yyyyMMddHHmmss":
                    formatyyyyMMddhhmmss14 = true;
                    break;
                default:
                    break;
            }
        }
        this.formatMillis = formatMillis;
        this.formatISO8601 = formatISO8601;
        this.formatUnixTime = formatUnixTime;
        this.formatyyyyMMdd8 = formatyyyyMMdd8;
        this.formatyyyyMMddhhmmss14 = formatyyyyMMddhhmmss14;
        this.formatyyyyMMddhhmmss19 = formatyyyyMMddhhmmss19;
    }

    @Override
    public boolean isDateFormatMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDateFormatISO8601() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DateTimeFormatter getFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjectWriter getObjectWriter(JSONWriter jsonWriter, Class valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeDate(JSONWriter jsonWriter, long timeMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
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
