package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.codec.DateTimeCodec;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderImplDate;
import com.alibaba.fastjson2.writer.ObjectWriter;
import java.io.Reader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

public class JdbcSupport {

    static Class CLASS_STRUCT;

    static volatile boolean CLASS_STRUCT_ERROR;

    static Class CLASS_CLOB;

    static volatile boolean CLASS_CLOB_ERROR;

    static Constructor CONSTRUCTOR_TIMESTAMP;

    static volatile boolean CONSTRUCTOR_TIMESTAMP_ERROR;

    static Constructor CONSTRUCTOR_DATE;

    static volatile boolean CONSTRUCTOR_DATE_ERROR;

    static Constructor CONSTRUCTOR_TIME;

    static volatile boolean CONSTRUCTOR_TIME_ERROR;

    public static ObjectReader createTimeReader(Class objectClass, String format, Locale locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectReader createTimestampReader(Class objectClass, String format, Locale locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectReader createDateReader(Class objectClass, String format, Locale locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriter createTimeWriter(String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object createTimestamp(long millis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object createDate(long millis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object createTime(long millis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriter createClobWriter(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriter createTimestampWriter(Class objectClass, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isClob(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class ClobWriter implements ObjectWriter {

        final Class objectClass;

        public ClobWriter(Class objectClass) {
            if (CLASS_CLOB == null && !CLASS_CLOB_ERROR) {
                try {
                    CLASS_CLOB = Class.forName("java.sql.Clob");
                } catch (Throwable e) {
                    CLASS_CLOB_ERROR = true;
                }
            }
            if (CLASS_CLOB == null) {
                throw new JSONException("class java.sql.Clob not found");
            }
            this.objectClass = objectClass;
        }

        @Override
        public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class TimeReader extends ObjectReaderImplDate {

        public TimeReader(String format, Locale locale) {
            super(format, locale);
        }

        @Override
        public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class TimeWriter extends DateTimeCodec implements ObjectWriter {

        public static final TimeWriter INSTANCE = new TimeWriter(null);

        public TimeWriter(String format) {
            super(format);
        }

        @Override
        public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class TimestampWriter extends DateTimeCodec implements ObjectWriter {

        public TimestampWriter(String format) {
            super(format);
        }

        @Override
        public void writeJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class TimestampReader extends ObjectReaderImplDate {

        public TimestampReader(String format, Locale locale) {
            super(format, locale);
        }

        @Override
        public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Object createTimestamp(long millis, int nanos) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DateReader extends ObjectReaderImplDate {

        public DateReader(String format, Locale locale) {
            super(format, locale);
        }

        @Override
        public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static boolean isStruct(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
