package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import java.io.Closeable;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.util.Collection;
import java.util.List;

public class DefaultJSONParser implements Closeable {

    private final JSONReader reader;

    private final ParserConfig config;

    private final JSONScanner lexer;

    private Object input;

    public DefaultJSONParser(String text) {
        this(JSONReader.of(text), ParserConfig.global);
        this.input = text;
    }

    public DefaultJSONParser(final Object input, final JSONLexer lexer, final ParserConfig config) {
        this.lexer = (JSONScanner) lexer;
        this.reader = lexer.getReader();
        this.config = config;
        this.input = input;
    }

    public ParserConfig getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DefaultJSONParser(String text, ParserConfig config) {
        this(JSONReader.of(text), config);
    }

    public DefaultJSONParser(JSONReader reader, ParserConfig config) {
        this.reader = reader;
        this.config = config;
        this.lexer = new JSONScanner(this.reader);
    }

    public JSONLexer getLexer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONReader getRawReader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object parse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> List<T> parseArray(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void parseArray(Type type, Collection array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void parseArray(Class<?> clazz, @SuppressWarnings("rawtypes") Collection array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] parseArray(Type[] types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void parseArray(final Collection array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T parseObject(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T parseObject(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void parseObject(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public Object parse(Object fieldName) {
        return reader.readAny();
    }

    @Deprecated
    public void handleResovleTask(Object value) {
        reader.handleResolveTasks(value);
    }

    public void handleResolveTasks(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void accept(final int token) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject parseObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void config(Feature feature, boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnabled(Feature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
