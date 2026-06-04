package com.alibaba.fastjson2.support.csv;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.reader.*;
import com.alibaba.fastjson2.stream.StreamReader;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Function;
import static com.alibaba.fastjson2.support.csv.CSVReaderUTF8.containsQuoteOrLineSeparator;
import static com.alibaba.fastjson2.util.DateUtils.DEFAULT_ZONE_ID;

final class CSVReaderUTF16<T> extends CSVReader<T> {

    static final Map<Long, Function<Consumer, CharArrayValueConsumer>> valueConsumerCreators = new ConcurrentHashMap<>();

    CharArrayValueConsumer valueConsumer;

    char[] buf;

    Reader input;

    CSVReaderUTF16(Feature... features) {
        for (Feature feature : features) {
            this.features |= feature.mask;
        }
    }

    CSVReaderUTF16(Reader input, Class<T> objectClass) {
        super(objectClass);
        this.input = input;
    }

    CSVReaderUTF16(Reader input, CharArrayValueConsumer valueConsumer) {
        this.valueConsumer = valueConsumer;
        this.input = input;
    }

    CSVReaderUTF16(Reader input, Type[] types) {
        super(types);
        this.input = input;
    }

    CSVReaderUTF16(char[] bytes, int off, int len, Class<T> objectClass) {
        super(objectClass);
        this.buf = bytes;
        this.off = off;
        this.end = off + len;
    }

    CSVReaderUTF16(char[] bytes, int off, int len, CharArrayValueConsumer valueConsumer) {
        this.valueConsumer = valueConsumer;
        this.buf = bytes;
        this.off = off;
        this.end = off + len;
    }

    CSVReaderUTF16(char[] bytes, int off, int len, Type[] types) {
        super(types);
        this.buf = bytes;
        this.off = off;
        this.end = off + len;
    }

    protected boolean seekLine() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Object readValue(char[] chars, int off, int len, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] readLineValues(boolean strings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void statAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void statAll(int maxRows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readLineObjectAll(boolean readHeader, Consumer<T> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readAll(int maxRows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readAll(CharArrayValueConsumer<T> consumer, int maxRows) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class CharArrayConsumerImpl<T> implements CharArrayValueConsumer {

        protected T object;

        final Consumer<T> consumer;

        public CharArrayConsumerImpl(Consumer<T> consumer) {
            this.consumer = consumer;
        }

        @Override
        public final void beforeRow(int row) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(int row, int column, char[] bytes, int off, int len) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void afterRow(int row) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
