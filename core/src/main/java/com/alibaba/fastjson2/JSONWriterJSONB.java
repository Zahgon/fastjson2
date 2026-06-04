package com.alibaba.fastjson2;

import com.alibaba.fastjson2.internal.trove.map.hash.TLongIntHashMap;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.writer.ObjectWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.time.*;
import java.util.*;
import static com.alibaba.fastjson2.JSONB.Constants.*;
import static com.alibaba.fastjson2.JSONFactory.*;
import static com.alibaba.fastjson2.JSONWriter.Feature.*;
import static com.alibaba.fastjson2.util.DateUtils.OFFSET_8_ZONE_ID_NAME;
import static com.alibaba.fastjson2.util.DateUtils.SHANGHAI_ZONE_ID_NAME;
import static com.alibaba.fastjson2.util.IOUtils.*;
import static com.alibaba.fastjson2.util.JDKUtils.*;
import static com.alibaba.fastjson2.util.TypeUtils.*;

final class JSONWriterJSONB extends JSONWriter {

    // optimize for write ZonedDateTime
    static final byte[] SHANGHAI_ZONE_ID_NAME_BYTES = JSONB.toBytes(SHANGHAI_ZONE_ID_NAME);

    static final byte[] OFFSET_8_ZONE_ID_NAME_BYTES = JSONB.toBytes(OFFSET_8_ZONE_ID_NAME);

    private final CacheItem cacheItem;

    byte[] bytes;

    TLongIntHashMap symbols;

    int symbolIndex;

    private long rootTypeNameHash;

    JSONWriterJSONB(Context ctx, SymbolTable symbolTable) {
        super(ctx, symbolTable, true, StandardCharsets.UTF_8);
        cacheItem = CACHE_ITEMS[System.identityHashCode(Thread.currentThread()) & (CACHE_ITEMS.length - 1)];
        byte[] bytes = BYTES_UPDATER.getAndSet(cacheItem, null);
        if (bytes == null) {
            bytes = new byte[8192];
        }
        this.bytes = bytes;
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeAny(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void endObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray(Object array, int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray3() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray4() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray5() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray6() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray7() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray8() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray9() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray10() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray11() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray12() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray13() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray14() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void startArray15() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeRaw(byte b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeChar(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeStringNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void endArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeComma() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void write0(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(boolean[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(short[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(int[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(long[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(float[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(double[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(char[] chars, int coff, int len, boolean quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeStringLatin1(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(char[] chars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(char[] chars, int charsOff, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeString0(char[] chars, int coff, int strlen) {
        int off = this.off;
        byte[] bytes = this.bytes;
        boolean ascii = true;
        if (strlen < STR_ASCII_FIX_LEN) {
            int minCapacity = off + 1 + strlen;
            if (minCapacity > bytes.length) {
                bytes = grow(minCapacity);
            }
            bytes[off++] = (byte) (strlen + BC_STR_ASCII_FIX_MIN);
            for (int i = coff, end = coff + strlen; i < end; i++) {
                char ch = chars[i];
                if (ch > 0x00FF) {
                    ascii = false;
                    break;
                }
                bytes[off++] = (byte) ch;
            }
            if (ascii) {
                this.off = off;
                return;
            }
            off = this.off;
        } else {
            ascii = isLatin1(chars, coff, strlen);
        }
        int minCapacity = (ascii ? strlen : strlen * 3) + off + 6;
        if (minCapacity > bytes.length) {
            bytes = grow(minCapacity);
        }
        if (ascii) {
            off = writeStringLatin1(bytes, off, chars, coff, strlen);
        } else {
            off = writeUTF8(bytes, off, chars, coff, strlen);
        }
        this.off = off;
    }

    private static int writeStringLatin1(byte[] bytes, int off, char[] chars, int coff, int strlen) {
        if (strlen <= STR_ASCII_FIX_LEN) {
            bytes[off++] = (byte) (strlen + BC_STR_ASCII_FIX_MIN);
        } else {
            bytes[off] = BC_STR_ASCII;
            if (strlen <= INT32_BYTE_MAX) {
                putShortBE(bytes, off + 1, (short) ((BC_INT32_BYTE_ZERO << 8) + strlen));
                off += 3;
            } else {
                off = JSONB.IO.writeInt32(bytes, off + 1, strlen);
            }
        }
        for (int i = 0; i < strlen; i++) {
            bytes[off++] = (byte) chars[coff + i];
        }
        return off;
    }

    private static int writeUTF8(byte[] bytes, int off, char[] chars, int coff, int strlen) {
        int maxSize = strlen * 3;
        int lenByteCnt = sizeOfInt(maxSize);
        int result = IOUtils.encodeUTF8(chars, coff, strlen, bytes, off + lenByteCnt + 1);
        int utf8len = result - off - lenByteCnt - 1;
        int utf8lenByteCnt = sizeOfInt(utf8len);
        if (lenByteCnt != utf8lenByteCnt) {
            System.arraycopy(bytes, off + lenByteCnt + 1, bytes, off + utf8lenByteCnt + 1, utf8len);
        }
        bytes[off] = BC_STR_UTF8;
        return JSONB.IO.writeInt32(bytes, off + 1, utf8len) + utf8len;
    }

    public void writeString(String[] strings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeSymbol(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeTypeName(String typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean writeTypeName(byte[] typeName, long hash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean writeTypeNameSymbol(int symbol) {
        int off = this.off;
        byte[] bytes = this.bytes;
        if (off + 7 > bytes.length) {
            bytes = grow(off + 7);
        }
        bytes[off] = BC_TYPED_ANY;
        this.off = JSONB.IO.writeInt32(bytes, off + 1, -symbol);
        return false;
    }

    static int sizeOfInt(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeString(List<String> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeString(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeStringUTF16(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean tryWriteStringUTF16(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int writeUTF8(byte[] bytes, int off, byte[] value, int utf8len, int asciiCount, int lenByteCnt) {
        final byte strtype;
        if (utf8len * 2 == value.length) {
            if (asciiCount <= STR_ASCII_FIX_LEN) {
                bytes[off] = (byte) (BC_STR_ASCII_FIX_MIN + utf8len);
                System.arraycopy(bytes, off + 1 + lenByteCnt, bytes, off + 1, utf8len);
                return utf8len + 1;
            }
            strtype = BC_STR_ASCII;
        } else {
            strtype = BC_STR_UTF8;
        }
        int utf8lenByteCnt = sizeOfInt(utf8len);
        if (lenByteCnt != utf8lenByteCnt) {
            System.arraycopy(bytes, off + lenByteCnt + 1, bytes, off + utf8lenByteCnt + 1, utf8len);
        }
        int start = off;
        bytes[off] = strtype;
        off = JSONB.IO.writeInt32(bytes, off + 1, utf8len);
        return (off - start) + utf8len;
    }

    private static int writeUTF16(byte[] bytes, int off, byte[] value) {
        int start = off;
        bytes[off] = JDKUtils.BIG_ENDIAN ? BC_STR_UTF16BE : BC_STR_UTF16LE;
        off = JSONB.IO.writeInt32(bytes, off + 1, value.length);
        System.arraycopy(value, 0, bytes, off, value.length);
        return value.length + off - start;
    }

    @Override
    public final Object ensureCapacity(int minCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private byte[] grow1(int off) {
        byte[] bytes = this.bytes;
        if (off == bytes.length) {
            bytes = grow(off + 1);
        }
        return bytes;
    }

    private byte[] grow(int minCapacity) {
        grow0(minCapacity);
        return bytes;
    }

    private void grow0(int minCapacity) {
        bytes = Arrays.copyOf(bytes, newCapacity(minCapacity, bytes.length));
    }

    @Override
    public void writeMillis(long millis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeInt64(Long i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeInt64(long val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeInt64(long[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeListInt64(List<Long> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeFloat(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeFloat(float[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeDouble(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeDouble(double[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeInt16(short[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeInt32(int[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeInt8(byte[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeInt8(byte val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeInt16(short val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeEnum(Enum e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeInt32(Integer i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeInt32(int val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeListInt32(List<Integer> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeArrayNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeArrayNull(long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeRaw(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeRaw(byte[] raw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeSymbol(int symbol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeNameRaw(byte[] name, long nameHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeLocalDate(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeLocalTime(LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeLocalDateTime(LocalDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeZonedDateTime(ZonedDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeOffsetDateTime(OffsetDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeOffsetTime(OffsetTime offsetTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeInstant(Instant instant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeUUID(UUID value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeBigInt(BigInteger value, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeBinary(byte[] binary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeDecimal(BigDecimal value, long features, DecimalFormat format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeBool(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeBool(boolean[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeReference(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeDateTime14(int year, int month, int dayOfMonth, int hour, int minute, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeDateTime19(int year, int month, int dayOfMonth, int hour, int minute, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeDateTimeISO8601(int year, int month, int dayOfMonth, int hour, int minute, int second, int millis, int offsetSeconds, boolean timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeDateYYYMMDD8(int year, int month, int dayOfMonth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeDateYYYMMDD10(int year, int month, int dayOfMonth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeTimeHHMMSS8(int hour, int minute, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeBase64(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeHex(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeRaw(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeNameRaw(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName2Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName3Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName4Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName5Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName6Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName7Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName8Raw(long name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName9Raw(long name0, int name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName10Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName11Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName12Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName13Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName14Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName15Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeName16Raw(long name0, long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeNameRaw(char[] chars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeNameRaw(char[] bytes, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeColon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(List array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(Map map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] getBytes(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int flushTo(OutputStream to) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int flushTo(OutputStream out, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void println() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
