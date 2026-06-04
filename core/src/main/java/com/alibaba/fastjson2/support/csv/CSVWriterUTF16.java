package com.alibaba.fastjson2.support.csv;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.NumberUtils;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.ZoneId;

final class CSVWriterUTF16 extends CSVWriter {

    final Writer out;

    final char[] chars;

    private static final int DOUBLE_QUOTE_2_UTF16 = '"' | ('"' << 16);

    CSVWriterUTF16(Writer out, ZoneId zoneId, Feature... features) {
        super(zoneId, features);
        this.out = out;
        this.chars = new char[1024 * 512];
    }

    void writeDirect(char[] bytes, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeComma() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void writeQuote() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBoolean(boolean v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt64(long longValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDateYYYMMDD10(int year, int month, int dayOfMonth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDateTime19(int year, int month, int dayOfMonth, int hour, int minute, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeString(final String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt32(int intValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDouble(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeFloat(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeString(byte[] utf8) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDecimal(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDecimal(long unscaledVal, int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void writeRaw(char[] chars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLocalDateTime(LocalDateTime ldt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void writeRaw(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void checkCapacity(int incr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
