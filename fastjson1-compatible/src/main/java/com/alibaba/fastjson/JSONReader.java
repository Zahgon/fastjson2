package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.Feature;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Locale;
import java.util.TimeZone;

public class JSONReader implements Closeable {

    private final Reader input;

    private final com.alibaba.fastjson2.JSONReader raw;

    public JSONReader(Reader reader) {
        this(reader, new Feature[0]);
    }

    public JSONReader(Reader input, Feature... features) {
        com.alibaba.fastjson2.JSONReader.Context context = JSON.createReadContext(JSON.DEFAULT_PARSER_FEATURE, features);
        this.raw = com.alibaba.fastjson2.JSONReader.of(input, context);
        this.input = input;
        for (int i = 0; i < features.length; i++) {
            if (features[i] == Feature.SupportArrayToBean) {
                context.config(com.alibaba.fastjson2.JSONReader.Feature.SupportArrayToBean);
            }
        }
    }

    public void setLocale(Locale locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTimzeZone(TimeZone timezone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T readObject(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object readObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readObject(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer readInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long readLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String readString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void endArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void endObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Locale getLocal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeZone getTimeZone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void config(Feature feature, boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
