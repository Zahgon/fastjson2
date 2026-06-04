package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.DateUtils;
import java.io.Closeable;
import java.math.BigDecimal;
import java.util.Calendar;

public class JSONScanner extends JSONLexerBase implements Closeable {

    private final JSONReader reader;

    private boolean orderedField;

    protected int token;

    private String strVal;

    protected Calendar calendar;

    protected String str;

    public JSONScanner(JSONReader reader) {
        this.reader = reader;
    }

    public JSONScanner(String str) {
        this.reader = JSONReader.of(str);
        this.str = str;
    }

    public JSONScanner(String str, int features) {
        this.reader = JSONReader.of(str, JSON.createReadContext(features));
    }

    public Calendar getCalendar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean scanISO8601DateIfMatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean scanISO8601DateIfMatch(boolean strict) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONReader getReader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOrderedField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String stringVal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigDecimal decimalValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int token() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void config(Feature feature, boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnabled(Feature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isBlankInput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int intValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long longValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void nextToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char getCurrent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void nextToken(int expect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEOF() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
