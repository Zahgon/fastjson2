package com.alibaba.fastjson2;

import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.NumberUtils;
import com.alibaba.fastjson2.util.StringUtils;
import com.alibaba.fastjson2.writer.ObjectWriter;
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
import static com.alibaba.fastjson2.util.TypeUtils.isInt64;

final class JSONWriterUTF8 extends JSONWriter {

    static final long REF;

    static final short QUOTE2_COLON, QUOTE_COLON;

    static {
        byte[] chars = { '{', '"', '$', 'r', 'e', 'f', '"', ':' };
        REF = UNSAFE.getLong(chars, ARRAY_CHAR_BASE_OFFSET);
        QUOTE2_COLON = UNSAFE.getShort(chars, ARRAY_CHAR_BASE_OFFSET + 6);
        chars[6] = '\'';
        QUOTE_COLON = UNSAFE.getShort(chars, ARRAY_CHAR_BASE_OFFSET + 6);
    }

    final CacheItem cacheItem;

    byte[] bytes;

    private final long byteVectorQuote;

    JSONWriterUTF8(Context ctx) {
        super(ctx, null, false, StandardCharsets.UTF_8);
        int cacheIndex = System.identityHashCode(Thread.currentThread()) & (CACHE_ITEMS.length - 1);
        cacheItem = CACHE_ITEMS[cacheIndex];
        byte[] bytes = BYTES_UPDATER.getAndSet(cacheItem, null);
        if (bytes == null) {
            bytes = new byte[8192];
        }
        this.bytes = bytes;
        this.byteVectorQuote = this.useSingleQuote ? ~0x2727_2727_2727_2727L : ~0x2222_2222_2222_2222L;
    }

    public final void writeNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeReference(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeBase64(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeHex(byte[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final byte[] getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final byte[] getBytes(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int flushTo(OutputStream to) throws IOException {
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

    public final void writeString(String[] strings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeString(List<String> list) {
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
        writeRaw((byte) quote);
    }

    @Override
    public void writeString(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeStringJDK8(String str) {
        char[] chars = getCharArray(str);
        boolean browserSecure = (context.features & BrowserSecure.mask) != 0;
        boolean escapeNoneAscii = (context.features & EscapeNoneAscii.mask) != 0;
        int off = this.off;
        // ensureCapacity
        int minCapacity = off + // utf8 3 bytes
        chars.length * 3 + 2;
        if (escapeNoneAscii || browserSecure) {
            minCapacity += chars.length * 3;
        }
        byte[] bytes = this.bytes;
        if (minCapacity > bytes.length) {
            bytes = grow(minCapacity);
        }
        bytes[off++] = (byte) quote;
        int i = 0;
        for (; i < chars.length; i++) {
            char c0 = chars[i];
            if (c0 == quote || c0 == '\\' || c0 < ' ' || c0 > 0x007F || (browserSecure && (c0 == '<' || c0 == '>' || c0 == '(' || c0 == ')'))) {
                break;
            }
            bytes[off++] = (byte) c0;
        }
        if (i == chars.length) {
            bytes[off] = (byte) quote;
            this.off = off + 1;
            return;
        }
        this.off = off;
        if (i < chars.length) {
            writeStringEscapedRest(chars, chars.length, browserSecure, escapeNoneAscii, i);
        }
        this.bytes[this.off++] = (byte) quote;
    }

    public final void writeStringLatin1(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void writeStringLatin1BrowserSecure(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeStringUTF16(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeString(final char[] chars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeString(final char[] chars, int stroff, int strlen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void writeStringEscaped(byte[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void writeStringEscapedRest(char[] chars, int end, boolean browserSecure, boolean escapeNoneAscii, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeString(char[] chars, int offset, int len, boolean quoted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeChar(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeUUID(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extract the least significant 4 bytes from the input integer i, convert each byte into its corresponding 2-digit
     * hexadecimal representation, concatenate these hexadecimal strings into one continuous string, and then interpret
     * this string as a hexadecimal number to form and return a long value.
     */
    private static long hex8(long i) {
        i = expand(i);
        /*
            Use long to simulate vector operations and generate 8 hexadecimal characters at a time.
            ------------
            0  = 0b0000_0000 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 0  + 0x30 + (i & 0xF) => '0'
            1  = 0b0000_0001 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 0  + 0x30 + (i & 0xF) => '1'
            2  = 0b0000_0010 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 0  + 0x30 + (i & 0xF) => '2'
            3  = 0b0000_0011 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 0  + 0x30 + (i & 0xF) => '3'
            4  = 0b0000_0100 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 0  + 0x30 + (i & 0xF) => '4'
            5  = 0b0000_0101 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 0  + 0x30 + (i & 0xF) => '5'
            6  = 0b0000_0110 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 0  + 0x30 + (i & 0xF) => '6'
            7  = 0b0000_0111 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 0  + 0x30 + (i & 0xF) => '7'
            8  = 0b0000_1000 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 0  + 0x30 + (i & 0xF) => '8'
            9  = 0b0000_1001 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 0  + 0x30 + (i & 0xF) => '9'
            10 = 0b0000_1010 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 39 + 0x30 + (i & 0xF) => 'a'
            11 = 0b0000_1011 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 39 + 0x30 + (i & 0xF) => 'b'
            12 = 0b0000_1100 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 39 + 0x30 + (i & 0xF) => 'c'
            13 = 0b0000_1101 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 39 + 0x30 + (i & 0xF) => 'd'
            14 = 0b0000_1110 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 39 + 0x30 + (i & 0xF) => 'e'
            15 = 0b0000_1111 => m = ((i + 6) & 0x10); (m << 1) + (m >> 1) - (m >> 4) => 39 + 0x30 + (i & 0xF) => 'f'
         */
        long m = (i + 0x0606_0606_0606_0606L) & 0x1010_1010_1010_1010L;
        long v = ((m << 1) + (m >> 1) - (m >> 4)) + 0x3030_3030_3030_3030L + i;
        if (!BIG_ENDIAN) {
            v = Long.reverseBytes(v);
        }
        return v;
    }

    /**
     * A faster alternative that is functionally equivalent to Long.expand(i, 0x0F0F_0F0F_0F0F_0F0FL)
     */
    private static long expand(long i) {
        long t = i << 16;
        i = (i & ~0xFFFF00000000L) | (t & 0xFFFF00000000L);
        t = i << 8;
        i = (i & ~0xFF000000FF0000L) | (t & 0xFF000000FF0000L);
        t = i << 4;
        i = (i & ~0xF000F000F000F00L) | (t & 0xF000F000F000F00L);
        return i & 0x0F0F_0F0F_0F0F_0F0FL;
    }

    @Override
    public final void writeRaw(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeRaw(byte[] raw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeNameRaw(byte[] name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeName2Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int indent(byte[] bytes, int off) {
        bytes[off] = '\n';
        int toIndex = off + 1 + pretty * level;
        Arrays.fill(bytes, off + 1, toIndex, pretty == PRETTY_TAB ? (byte) '\t' : (byte) ' ');
        return toIndex;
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
    public void writeName8Raw(long name) {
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

    public final void writeRaw(byte b) {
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
    public final void writeNameRaw(byte[] name, int coff, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Object ensureCapacity(int minCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private byte[] grow(int minCapacity) {
        grow0(minCapacity);
        return bytes;
    }

    private byte[] grow1(int off) {
        byte[] bytes = this.bytes;
        if (off == bytes.length) {
            bytes = grow(off + 1);
        }
        return bytes;
    }

    private void grow0(int minCapacity) {
        // minCapacity is usually close to size, so this is a win:
        bytes = Arrays.copyOf(bytes, newCapacity(minCapacity, bytes.length));
    }

    public final void writeInt32(int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt8(byte i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt8(byte[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt16(short i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt32(Integer i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt32(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeListInt32(List<Integer> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeInt64(long[] values) {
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
    public final void writeDouble(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeFloat(float[] values) {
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

    public final void writeOffsetTime(OffsetTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeBigInt(BigInteger value, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeDateTimeISO8601(int year, int month, int dayOfMonth, int hour, int minute, int second, int millis, int offsetSeconds, boolean timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeDecimal(BigDecimal value, long features, DecimalFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeNameRaw(char[] chars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeNameRaw(char[] bytes, int offset, int len) {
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

    public void writeBool(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int flushTo(OutputStream out, Charset charset) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
