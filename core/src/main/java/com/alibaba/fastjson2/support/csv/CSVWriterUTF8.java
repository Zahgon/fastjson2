package com.alibaba.fastjson2.support.csv;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.util.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.ZoneId;

final class CSVWriterUTF8 extends CSVWriter {

    private static final short DOUBLE_QUOTE_2_LATIN1 = 0x22 | (0x22 << 8);

    final OutputStream out;

    final Charset charset;

    final byte[] bytes;

    CSVWriterUTF8(OutputStream out, Charset charset, ZoneId zoneId, Feature... features) {
        super(zoneId, features);
        this.out = out;
        this.charset = charset;
        this.bytes = new byte[1024 * 512];
    }

    void writeDirect(byte[] bytes, int off, int len) {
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

    public void writeString(String value) {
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

    private void writeRaw(byte[] strBytes) {
        if (strBytes.length + off < bytes.length) {
            System.arraycopy(strBytes, 0, bytes, off, strBytes.length);
            off += strBytes.length;
        } else {
            flush();
            if (strBytes.length >= bytes.length) {
                writeDirect(strBytes, 0, strBytes.length);
            } else {
                System.arraycopy(strBytes, 0, bytes, off, strBytes.length);
                off += strBytes.length;
            }
        }
    }

    protected void writeRaw(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLocalDateTime(LocalDateTime ldt) {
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
