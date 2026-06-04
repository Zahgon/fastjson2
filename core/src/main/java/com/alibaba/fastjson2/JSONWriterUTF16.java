package com.alibaba.fastjson2;

import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.NumberUtils;
import com.alibaba.fastjson2.util.StringUtils;
import com.alibaba.fastjson2.writer.ObjectWriter;
import sun.misc.Unsafe;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.time.*;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import static com.alibaba.fastjson2.JSONFactory.*;
import static com.alibaba.fastjson2.JSONWriter.Feature.*;
import static com.alibaba.fastjson2.util.IOUtils.*;
import static com.alibaba.fastjson2.util.JDKUtils.*;
import static com.alibaba.fastjson2.util.TypeUtils.*;

class JSONWriterUTF16 extends JSONWriter {

    static final long BYTE_VEC_64_SINGLE_QUOTE = 0x00270027_00270027L;

    static final long BYTE_VEC_64_DOUBLE_QUOTE = 0x00220022_00220022L;

    static final long REF_0, REF_1;

    static final int QUOTE2_COLON, QUOTE_COLON;

    static final int[] HEX256;

    static {
        int[] digits = new int[16 * 16];
        for (int i = 0; i < 16; i++) {
            int hi = (short) (i < 10 ? i + '0' : i - 10 + 'a');
            for (int j = 0; j < 16; j++) {
                int lo = (short) (j < 10 ? j + '0' : j - 10 + 'a');
                digits[(i << 4) + j] = (hi | (lo << 16));
            }
        }
        if (BIG_ENDIAN) {
            for (int i = 0; i < digits.length; i++) {
                digits[i] = Integer.reverseBytes(digits[i] << 8);
            }
        }
        HEX256 = digits;
        // char[] chars = new char[] {'\"', ':'};
        char[] chars = { '{', '"', '$', 'r', 'e', 'f', '"', ':' };
        REF_0 = UNSAFE.getLong(chars, ARRAY_CHAR_BASE_OFFSET);
        REF_1 = UNSAFE.getLong(chars, ARRAY_CHAR_BASE_OFFSET + 8);
        QUOTE2_COLON = UNSAFE.getInt(chars, ARRAY_CHAR_BASE_OFFSET + 12);
        chars[6] = '\'';
        QUOTE_COLON = UNSAFE.getInt(chars, ARRAY_CHAR_BASE_OFFSET + 12);
    }

    protected char[] chars;

    final CacheItem cacheItem;

    protected final long byteVectorQuote;

    JSONWriterUTF16(Context ctx) {
        super(ctx, null, false, StandardCharsets.UTF_16);
        int cacheIndex = System.identityHashCode(Thread.currentThread()) & (CACHE_ITEMS.length - 1);
        cacheItem = CACHE_ITEMS[cacheIndex];
        char[] chars = CHARS_UPDATER.getAndSet(cacheItem, null);
        if (chars == null) {
            chars = new char[8192];
        }
        this.chars = chars;
        this.byteVectorQuote = this.useSingleQuote ? ~0x2727_2727_2727_2727L : ~0x2222_2222_2222_2222L;
    }

    public final void writeNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void flushTo(java.io.Writer to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final void write0(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeColon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void startObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void endObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeComma() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void startArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void endArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeString(List<String> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeStringLatin1(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long expand(long i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void writeStringLatin1BrowserSecure(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeStringUTF16(final byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final void writeStringBrowserSecure(char[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final void writeStringUTF16BrowserSecure(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void writeStringEscape(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void writeStringEscapeUTF16(byte[] str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void writeStringEscape(char[] str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void writeStringEscape(byte[] str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeString(char[] str, int offset, int len, boolean quoted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeString(String[] strings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeReference(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeBase64(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeHex(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeBigInt(BigInteger value, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeDecimal(BigDecimal value, long features, DecimalFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void putLong(char[] buf, int off, int b0, int b1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeUUID(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeRaw(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeRaw(char[] str, int coff, int strlen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeChar(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeRaw(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeRaw(char c0, char c1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeNameRaw(char[] name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName2Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName3Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName4Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName5Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName6Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName7Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName8Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName9Raw(long name0, int name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName10Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName11Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName12Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName13Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName14Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName15Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName16Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void putLong(char[] chars, int off, long name) {
        final long base = ARRAY_CHAR_BASE_OFFSET + ((long) off << 1);
        UNSAFE.putLong(chars, base, (name & 0xFFL) | ((name & 0xFF00L) << 8) | ((name & 0xFF_0000L) << 16) | ((name & 0xFF00_0000L) << 24));
        UNSAFE.putLong(chars, base + 8, ((name & 0xFF_0000_0000L) >> 32) | ((name & 0xFF00_0000_0000L) >> 24) | ((name & 0xFF_0000_0000_0000L) >> 16) | ((name & 0xFF00_0000_0000_0000L) >> 8));
    }

    private static void putLong(char[] chars, int off, long name, int name1) {
        final long base = ARRAY_CHAR_BASE_OFFSET + ((long) off << 1);
        UNSAFE.putLong(chars, base, (name & 0xFFL) | ((name & 0xFF00L) << 8) | ((name & 0xFF_0000L) << 16) | ((name & 0xFF00_0000L) << 24));
        UNSAFE.putLong(chars, base + 8, ((name & 0xFF_0000_0000L) >> 32) | ((name & 0xFF00_0000_0000L) >> 24) | ((name & 0xFF_0000_0000_0000L) >> 16) | ((name & 0xFF00_0000_0000_0000L) >> 8));
        UNSAFE.putLong(chars, base + 16, (name1 & 0xFFL) | ((name1 & 0xFF00L) << 8) | ((name1 & 0xFF0000L) << 16) | ((name1 & 0xFF00_0000L) << 24));
    }

    private static void putLong(char[] chars, int off, long name, long name1) {
        final long base = ARRAY_CHAR_BASE_OFFSET + ((long) off << 1);
        UNSAFE.putLong(chars, base, (name & 0xFFL) | ((name & 0xFF00L) << 8) | ((name & 0xFF_0000L) << 16) | ((name & 0xFF00_0000L) << 24));
        UNSAFE.putLong(chars, base + 8, ((name & 0xFF_0000_0000L) >> 32) | ((name & 0xFF00_0000_0000L) >> 24) | ((name & 0xFF_0000_0000_0000L) >> 16) | ((name & 0xFF00_0000_0000_0000L) >> 8));
        UNSAFE.putLong(chars, base + 16, (name1 & 0xFFL) | ((name1 & 0xFF00L) << 8) | ((name1 & 0xFF_0000L) << 16) | ((name1 & 0xFF00_0000L) << 24));
        UNSAFE.putLong(chars, base + 24, ((name1 & 0xFF_0000_0000L) >> 32) | ((name1 & 0xFF00_0000_0000L) >> 24) | ((name1 & 0xFF_0000_0000_0000L) >> 16) | ((name1 & 0xFF00_0000_0000_0000L) >> 8));
    }

    private int indent(char[] chars, int off) {
        chars[off] = '\n';
        int toIndex = off + 1 + pretty * level;
        Arrays.fill(chars, off + 1, toIndex, pretty == PRETTY_TAB ? '\t' : ' ');
        return toIndex;
    }

    @Override
    public final void writeNameRaw(char[] name, int coff, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Object ensureCapacity(int minCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final void ensureCapacityInternal(int minCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private char[] grow(int minCapacity) {
        grow0(minCapacity);
        return chars;
    }

    protected final void grow0(int minCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeInt32(int[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt8(byte i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeInt8(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt16(short i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt32(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt32(Integer i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt64(long[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeListInt32(List<Integer> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeListInt64(List<Long> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt64(long i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt64(Long i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeFloat(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeFloat(float[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeDouble(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeDoubleArray(double value0, double value1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeDouble(double[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeDateTime14(int year, int month, int dayOfMonth, int hour, int minute, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeDateTime19(int year, int month, int dayOfMonth, int hour, int minute, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeLocalDate(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeLocalDateTime(LocalDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeDateTimeISO8601(int year, int month, int dayOfMonth, int hour, int minute, int second, int millis, int offsetSeconds, boolean timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeDateYYYMMDD8(int year, int month, int dayOfMonth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeDateYYYMMDD10(int year, int month, int dayOfMonth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeTimeHHMMSS8(int hour, int minute, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeLocalTime(LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeZonedDateTime(ZonedDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeOffsetDateTime(OffsetDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeOffsetTime(OffsetTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeNameRaw(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int flushTo(OutputStream out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int flushTo(OutputStream out, Charset charset) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final byte[] getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final byte[] getBytes(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeRaw(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void write(Map<?, ?> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void write(List array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeString(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeString(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeString(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeString(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeString(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeQuote() {
        if (off == chars.length) {
            grow(off + 1);
        }
        chars[off++] = quote;
    }

    public final void writeString(final char[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeString(char[] str, int coff, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBool(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
