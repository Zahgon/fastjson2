package com.alibaba.fastjson2.stream;

import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.reader.FieldReader;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.support.csv.CSVReader;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public abstract class StreamReader<T> {

    protected static final int SIZE_512K = 1024 * 512;

    protected long features;

    protected Type[] types;

    protected ObjectReader[] typeReaders;

    protected Supplier objectCreator;

    protected FieldReader[] fieldReaders;

    protected int lineSize;

    protected int rowCount;

    protected int errorCount;

    protected int lineStart;

    protected int lineEnd;

    protected int lineNextStart;

    protected int end;

    protected int off;

    protected boolean inputEnd;

    protected boolean lineTerminated = true;

    protected Map<String, ColumnStat> columnStatsMap;

    protected List<String> columns;

    protected List<ColumnStat> columnStats;

    protected int[] mapping;

    public StreamReader() {
    }

    public StreamReader(Type[] types) {
        this.types = types;
        if (types.length == 0) {
            this.typeReaders = new ObjectReader[0];
            return;
        }
        ObjectReaderProvider provider = JSONFactory.getDefaultObjectReaderProvider();
        ObjectReader[] readers = new ObjectReader[types.length];
        for (int i = 0; i < types.length; i++) {
            Type type = types[i];
            if (type == String.class || type == Object.class) {
                readers[i] = null;
            } else {
                readers[i] = provider.getObjectReader(type);
            }
        }
        this.typeReaders = readers;
    }

    //
    //    public StreamReader(ObjectReaderAdapter objectReader) {
    //        this.objectReader = objectReader;
    //        this.fieldReaders = objectReader.getFieldReaders();
    //        this.types = new Type[fieldReaders.length];
    //        for (int i = 0; i < this.fieldReaders.length; i++) {
    //            Type fieldType = this.fieldReaders[i].fieldType;
    //            if (fieldType instanceof Class) {
    //                fieldType = TypeUtils.nonePrimitive((Class) fieldType);
    //            }
    //            this.types[i] = fieldType;
    //        }
    //    }
    protected abstract boolean seekLine() throws IOException;

    public abstract <T> T readLineObject();

    public enum Feature {

        IgnoreEmptyLine(1), ErrorAsNull(1 << 1);

        public final long mask;

        Feature(long mask) {
            this.mask = mask;
        }
    }

    public static class ColumnStat {

        @JSONField(ordinal = -1)
        public final String name;

        public int values;

        public int nulls;

        public int integers;

        public int doubles;

        public int numbers;

        public int dates;

        public int booleans;

        public int precision;

        public int scale;

        public int nonAsciiStrings;

        public int errors;

        public int maps;

        public int arrays;

        public ColumnStat(String name) {
            this.name = name;
        }

        public void stat(char[] bytes, int off, int len) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void stat(byte[] bytes, int off, int len, Charset charset) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void stat(String str) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getInferSQLType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Type getInferType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public <T> Stream<T> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> Stream<T> stream(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static class StreamReaderSpliterator<T> implements Spliterator<T> {

        private final StreamReader<T> streamReader;

        private Class<T> clazz;

        private CSVReader csvReader;

        public StreamReaderSpliterator(StreamReader<T> streamReader) {
            this.streamReader = streamReader;
            if (streamReader instanceof CSVReader) {
                CSVReader reader = (CSVReader) streamReader;
                if (!reader.isObjectSupport()) {
                    csvReader = reader;
                }
            }
        }

        public StreamReaderSpliterator(StreamReader<T> streamReader, Class<T> clazz) {
            this.streamReader = streamReader;
            this.clazz = clazz;
            if (streamReader instanceof CSVReader) {
                CSVReader reader = (CSVReader) streamReader;
                if (!reader.isObjectSupport()) {
                    csvReader = reader;
                }
            }
        }

        @Override
        public boolean tryAdvance(Consumer<? super T> action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private T next() {
            if (csvReader != null) {
                Object[] objects = csvReader.readLineValues();
                if (clazz != null & !clazz.isAssignableFrom(objects.getClass())) {
                    throw new ClassCastException(String.format("%s can not cast to %s", objects.getClass(), clazz));
                }
                return (T) objects;
            } else {
                return streamReader.readLineObject();
            }
        }

        @Override
        public Spliterator<T> trySplit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public long estimateSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int characteristics() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
