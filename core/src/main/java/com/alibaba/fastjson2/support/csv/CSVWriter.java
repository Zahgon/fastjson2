package com.alibaba.fastjson2.support.csv;

import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.util.*;
import com.alibaba.fastjson2.writer.FieldWriter;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import java.io.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.function.IntFunction;
import static com.alibaba.fastjson2.util.DateUtils.DEFAULT_ZONE_ID;

public abstract class CSVWriter implements Closeable, Flushable {

    private long features;

    final ZoneId zoneId;

    int off;

    CSVWriter(ZoneId zoneId, Feature... features) {
        for (Feature feature : features) {
            this.features |= feature.mask;
        }
        this.zoneId = zoneId;
    }

    public static CSVWriter of() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVWriter of(File file) throws FileNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVWriter of(File file, Charset charset) throws FileNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeLineObject(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeDate(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeInstant(Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLocalDate(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void writeLocalDateTime(LocalDateTime instant);

    //    protected abstract void writeDirect(byte[] bytes, int off, int len);
    public final void writeLine(int columnCount, IntFunction function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeLine(List values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeLine(Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void writeComma();

    protected abstract void writeQuote();

    public abstract void writeLine();

    public void writeValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBigInteger(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void writeBoolean(boolean booleanValue);

    public abstract void writeInt64(long longValue);

    public final void writeDate(long millis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void writeDateYYYMMDD10(int year, int month, int dayOfMonth);

    public abstract void writeDateTime19(int year, int month, int dayOfMonth, int hour, int minute, int second);

    public abstract void writeString(String value);

    public abstract void writeInt32(int intValue);

    public abstract void writeDouble(double value);

    public abstract void writeFloat(float value);

    public abstract void flush();

    public abstract void writeString(byte[] utf8);

    public abstract void writeDecimal(BigDecimal value);

    public abstract void writeDecimal(long unscaledVal, int scale);

    protected abstract void writeRaw(String str);

    @Override
    public abstract void close() throws IOException;

    public static CSVWriter of(OutputStream out, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVWriter of(OutputStream out, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVWriter of(OutputStream out, Charset charset, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVWriter of(Writer out) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVWriter of(Writer out, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum Feature {

        AlwaysQuoteStrings(1);

        public final long mask;

        Feature(long mask) {
            this.mask = mask;
        }
    }
}
