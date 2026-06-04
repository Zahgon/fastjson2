package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.codec.DateTimeCodec;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.support.LambdaMiscCodec;
import com.alibaba.fastjson2.writer.ObjectWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.function.*;
import static com.alibaba.fastjson2.JSONB.Constants.BC_LOCAL_DATE;
import static com.alibaba.fastjson2.JSONB.Constants.BC_LOCAL_DATETIME;

public class JodaSupport {

    static final long HASH_YEAR = Fnv.hashCode64("year");

    static final long HASH_MONTH = Fnv.hashCode64("month");

    static final long HASH_DAY = Fnv.hashCode64("day");

    static final long HASH_HOUR = Fnv.hashCode64("hour");

    static final long HASH_MINUTE = Fnv.hashCode64("minute");

    static final long HASH_SECOND = Fnv.hashCode64("second");

    static final long HASH_MILLIS = Fnv.hashCode64("millis");

    static final long HASH_CHRONOLOGY = Fnv.hashCode64("chronology");

    public static ObjectWriter createLocalDateTimeWriter(Class objectClass, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriter createLocalDateWriter(Class objectClass, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectReader createChronologyReader(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectReader createLocalDateReader(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectReader createLocalDateTimeReader(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectReader createInstantReader(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriter createGregorianChronologyWriter(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriter createISOChronologyWriter(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class InstantReader implements ObjectReader {

        final Class objectClass;

        final LongFunction constructor;

        InstantReader(Class objectClass) {
            this.objectClass = objectClass;
            try {
                this.constructor = LambdaMiscCodec.createLongFunction(objectClass.getConstructor(long.class));
            } catch (NoSuchMethodException e) {
                throw new JSONException("create joda instant reader error", e);
            }
        }

        @Override
        public Class getObjectClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object createInstance(Map map, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object createInstanceFromMillis(long millis) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class ChronologyReader implements ObjectReader {

        static final long HASH_ZONE_ID = Fnv.hashCode64("zoneId");

        final Class objectClass;

        final Class gregorianChronology;

        final Class dateTimeZone;

        final Function forID;

        final Function getInstance;

        final Object utc;

        ChronologyReader(Class objectClass) {
            this.objectClass = objectClass;
            ClassLoader classLoader = objectClass.getClassLoader();
            try {
                gregorianChronology = classLoader.loadClass("org.joda.time.chrono.GregorianChronology");
                dateTimeZone = classLoader.loadClass("org.joda.time.DateTimeZone");
                utc = gregorianChronology.getMethod("getInstanceUTC").invoke(null);
                forID = LambdaMiscCodec.createFunction(dateTimeZone.getMethod("forID", String.class));
                getInstance = LambdaMiscCodec.createFunction(gregorianChronology.getMethod("getInstance", dateTimeZone));
            } catch (ClassNotFoundException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
                throw new JSONException("create ChronologyReader error", e);
            }
        }

        @Override
        public Class getObjectClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class GregorianChronologyWriter implements ObjectWriter {

        final Class objectClass;

        final ToIntFunction getMinimumDaysInFirstWeek;

        final Function getZone;

        final Function getID;

        GregorianChronologyWriter(Class objectClass) {
            this.objectClass = objectClass;
            try {
                this.getMinimumDaysInFirstWeek = LambdaMiscCodec.createToIntFunction(objectClass.getMethod("getMinimumDaysInFirstWeek"));
                Method method = objectClass.getMethod("getZone");
                this.getZone = LambdaMiscCodec.createFunction(method);
                this.getID = LambdaMiscCodec.createFunction(method.getReturnType().getMethod("getID"));
            } catch (NoSuchMethodException e) {
                throw new JSONException("getMethod error", e);
            }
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

    static class ISOChronologyWriter implements ObjectWriter {

        final Class objectClass;

        final Function getZone;

        final Function getID;

        ISOChronologyWriter(Class objectClass) {
            this.objectClass = objectClass;
            try {
                Method method = objectClass.getMethod("getZone");
                this.getZone = LambdaMiscCodec.createFunction(method);
                this.getID = LambdaMiscCodec.createFunction(method.getReturnType().getMethod("getID"));
            } catch (NoSuchMethodException e) {
                throw new JSONException("getMethod error", e);
            }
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

    static class LocalDateReader implements ObjectReader {

        final Class objectClass;

        final Constructor constructor3;

        final Constructor constructor4;

        final Class classISOChronology;

        final Class classChronology;

        final Object utc;

        LocalDateReader(Class objectClass) {
            this.objectClass = objectClass;
            try {
                ClassLoader classLoader = objectClass.getClassLoader();
                classChronology = classLoader.loadClass("org.joda.time.Chronology");
                constructor3 = objectClass.getConstructor(int.class, int.class, int.class);
                constructor4 = objectClass.getConstructor(int.class, int.class, int.class, classChronology);
                classISOChronology = classLoader.loadClass("org.joda.time.chrono.ISOChronology");
                utc = classISOChronology.getMethod("getInstance").invoke(null);
            } catch (ClassNotFoundException | NoSuchMethodException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                throw new JSONException("create LocalDateWriter error", e);
            }
        }

        @Override
        public Class getObjectClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class LocalDateWriter extends DateTimeCodec implements ObjectWriter {

        final Class objectClass;

        final ToIntFunction getYear;

        final ToIntFunction getMonthOfYear;

        final ToIntFunction getDayOfMonth;

        final Function getChronology;

        final Class isoChronology;

        final Object utc;

        LocalDateWriter(Class objectClass, String format) {
            super(format);
            this.objectClass = objectClass;
            try {
                ClassLoader classLoader = objectClass.getClassLoader();
                isoChronology = classLoader.loadClass("org.joda.time.chrono.ISOChronology");
                Object instance = isoChronology.getMethod("getInstance").invoke(null);
                utc = isoChronology.getMethod("withUTC").invoke(instance);
                getYear = LambdaMiscCodec.createToIntFunction(objectClass.getMethod("getYear"));
                getMonthOfYear = LambdaMiscCodec.createToIntFunction(objectClass.getMethod("getMonthOfYear"));
                getDayOfMonth = LambdaMiscCodec.createToIntFunction(objectClass.getMethod("getDayOfMonth"));
                getChronology = LambdaMiscCodec.createFunction(objectClass.getMethod("getChronology"));
            } catch (ClassNotFoundException | NoSuchMethodException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                throw new JSONException("create LocalDateWriter error", e);
            }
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

    static class LocalDateTimeReader implements ObjectReader {

        final Class objectClass;

        final Constructor constructor7;

        final Constructor constructor8;

        final Class classISOChronology;

        final Class classChronology;

        final Object utc;

        LocalDateTimeReader(Class objectClass) {
            this.objectClass = objectClass;
            try {
                ClassLoader classLoader = objectClass.getClassLoader();
                classChronology = classLoader.loadClass("org.joda.time.Chronology");
                constructor7 = objectClass.getConstructor(int.class, int.class, int.class, int.class, int.class, int.class, int.class);
                constructor8 = objectClass.getConstructor(int.class, int.class, int.class, int.class, int.class, int.class, int.class, classChronology);
                classISOChronology = classLoader.loadClass("org.joda.time.chrono.ISOChronology");
                utc = classISOChronology.getMethod("getInstance").invoke(null);
            } catch (ClassNotFoundException | NoSuchMethodException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                throw new JSONException("create LocalDateWriter error", e);
            }
        }

        @Override
        public Class getObjectClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class LocalDateTimeWriter extends DateTimeCodec implements ObjectWriter {

        final Class objectClass;

        final Method getYear;

        final Method getMonthOfYear;

        final Method getDayOfMonth;

        final ToIntFunction getHourOfDay;

        final ToIntFunction getMinuteOfHour;

        final ToIntFunction getSecondOfMinute;

        final ToIntFunction getMillisOfSecond;

        final Function getChronology;

        final Class isoChronology;

        final Object utc;

        LocalDateTimeWriter(Class objectClass, String format) {
            super(format);
            this.objectClass = objectClass;
            try {
                ClassLoader classLoader = objectClass.getClassLoader();
                isoChronology = classLoader.loadClass("org.joda.time.chrono.ISOChronology");
                Object instance = isoChronology.getMethod("getInstance").invoke(null);
                utc = isoChronology.getMethod("withUTC").invoke(instance);
                getYear = objectClass.getMethod("getYear");
                getMonthOfYear = objectClass.getMethod("getMonthOfYear");
                getDayOfMonth = objectClass.getMethod("getDayOfMonth");
                getHourOfDay = LambdaMiscCodec.createToIntFunction(objectClass.getMethod("getHourOfDay"));
                getMinuteOfHour = LambdaMiscCodec.createToIntFunction(objectClass.getMethod("getMinuteOfHour"));
                getSecondOfMinute = LambdaMiscCodec.createToIntFunction(objectClass.getMethod("getSecondOfMinute"));
                getMillisOfSecond = LambdaMiscCodec.createToIntFunction(objectClass.getMethod("getMillisOfSecond"));
                getChronology = LambdaMiscCodec.createFunction(objectClass.getMethod("getChronology"));
            } catch (ClassNotFoundException | NoSuchMethodException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                throw new JSONException("create LocalDateWriter error", e);
            }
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

    public static final class DateTimeFromZDT implements Function {

        static Constructor CONS;

        static Method FOR_ID;

        @Override
        public Object apply(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static final class DateTime2ZDT implements Function {

        static Class CLASS;

        static ToIntFunction YEAR;

        static ToIntFunction MONTH;

        static ToIntFunction DAY_OF_MONTH;

        static ToIntFunction HOUR;

        static ToIntFunction MINUTE;

        static ToIntFunction SECOND;

        static ToIntFunction MILLIS;

        static Function GET_ZONE;

        static Function GET_ID;

        @Override
        public Object apply(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
