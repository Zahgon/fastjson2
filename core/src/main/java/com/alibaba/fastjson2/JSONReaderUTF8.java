package com.alibaba.fastjson2;

import com.alibaba.fastjson2.reader.ValueConsumer;
import com.alibaba.fastjson2.util.*;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.time.*;
import java.util.*;
import static com.alibaba.fastjson2.JSONFactory.*;
import static com.alibaba.fastjson2.util.DateUtils.*;
import static com.alibaba.fastjson2.util.Fnv.MAGIC_HASH_CODE;
import static com.alibaba.fastjson2.util.Fnv.MAGIC_PRIME;
import static com.alibaba.fastjson2.util.IOUtils.*;
import static com.alibaba.fastjson2.util.JDKUtils.*;
import static java.nio.charset.StandardCharsets.ISO_8859_1;
import static java.nio.charset.StandardCharsets.UTF_8;

class JSONReaderUTF8 extends JSONReader {

    static final int REF = BIG_ENDIAN ? 0x24726566 : 0x66657224;

    static final int ESCAPE_INDEX_NOT_SET = -2;

    static final byte INPUT_CODE_ASCII_NORMAL = 0, INPUT_CODE_ASCII_ESCAPE = 1, INPUT_CODE_UTF8_2 = 2, INPUT_CODE_UTF8_3 = 3, INPUT_CODE_UTF8_4 = 4, INPUT_CODE_ERROR = -1;

    protected static final byte[] INPUT_CODES;

    protected static final byte[] INPUT_CODES_SINGLE_QUOTE;

    static {
        final byte[] table = new byte[256];
        Arrays.fill(table, 0, 128, INPUT_CODE_ASCII_NORMAL);
        table['"'] = INPUT_CODE_ASCII_ESCAPE;
        table['\\'] = INPUT_CODE_ASCII_ESCAPE;
        for (int c = 128; c < 256; ++c) {
            byte code;
            // We'll add number of bytes needed for decoding
            if ((c & 0xE0) == 0xC0) {
                // 2 bytes (0x0080 - 0x07FF)
                code = INPUT_CODE_UTF8_2;
            } else if ((c & 0xF0) == 0xE0) {
                // 3 bytes (0x0800 - 0xFFFF)
                code = INPUT_CODE_UTF8_3;
            } else if ((c & 0xF8) == 0xF0) {
                // 4 bytes; double-char with surrogates and all...
                code = INPUT_CODE_UTF8_4;
            } else {
                // And -1 seems like a good "universal" error marker...
                code = INPUT_CODE_ERROR;
            }
            table[c] = code;
        }
        INPUT_CODES = table;
        byte[] table2 = table.clone();
        table2['\''] = INPUT_CODE_ASCII_ESCAPE;
        INPUT_CODES_SINGLE_QUOTE = table2;
    }

    protected int nextEscapeIndex = ESCAPE_INDEX_NOT_SET;

    protected final byte[] bytes;

    protected final int length;

    protected final int start;

    protected final int end;

    protected int nameBegin;

    protected int nameEnd;

    protected int nameLength;

    protected boolean nameAscii;

    protected int referenceBegin;

    protected final InputStream in;

    protected CacheItem cacheItem;

    JSONReaderUTF8(Context ctx, InputStream is) {
        super(ctx, false, true);
        int cacheIndex = System.identityHashCode(Thread.currentThread()) & (CACHE_ITEMS.length - 1);
        cacheItem = CACHE_ITEMS[cacheIndex];
        byte[] bytes = BYTES_UPDATER.getAndSet(cacheItem, null);
        int bufferSize = ctx.bufferSize;
        if (bytes == null) {
            bytes = new byte[bufferSize];
        }
        int off = 0;
        try {
            for (; ; ) {
                int n = is.read(bytes, off, bytes.length - off);
                if (n == -1) {
                    break;
                }
                off += n;
                if (off == bytes.length) {
                    bytes = Arrays.copyOf(bytes, bytes.length + bufferSize);
                }
            }
        } catch (IOException ioe) {
            throw new JSONException("read error", ioe);
        }
        this.bytes = bytes;
        this.offset = 0;
        this.length = off;
        this.in = is;
        this.start = 0;
        this.end = length;
        next();
        if (this.ch == '/') {
            skipComment();
        }
    }

    JSONReaderUTF8(Context ctx, ByteBuffer buffer) {
        super(ctx, false, true);
        int cacheIndex = System.identityHashCode(Thread.currentThread()) & (CACHE_ITEMS.length - 1);
        cacheItem = CACHE_ITEMS[cacheIndex];
        byte[] bytes = BYTES_UPDATER.getAndSet(cacheItem, null);
        final int remaining = buffer.remaining();
        if (bytes == null || bytes.length < remaining) {
            bytes = new byte[remaining];
        }
        buffer.get(bytes, 0, remaining);
        this.bytes = bytes;
        this.offset = 0;
        this.length = remaining;
        this.in = null;
        this.start = 0;
        this.end = length;
        next();
        if (this.ch == '/') {
            skipComment();
        }
    }

    JSONReaderUTF8(Context ctx, byte[] bytes, int offset, int length) {
        super(ctx, false, true);
        this.bytes = bytes;
        this.offset = offset;
        this.length = length;
        this.in = null;
        this.start = offset;
        this.end = offset + length;
        this.cacheItem = null;
        next();
    }

    static int indexOfSlash(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void char_utf8(int ch, int offset) {
        final byte[] bytes = this.bytes;
        switch((ch & 0xFF) >> 4) {
            case 12:
            case 13:
                {
                    /* 110x xxxx   10xx xxxx*/
                    ch = char2_utf8(ch & 0xFF, bytes[offset++], offset);
                    break;
                }
            case 14:
                {
                    /* 1110 xxxx  10xx xxxx  10xx xxxx */
                    ch = char2_utf8(ch & 0xFF, bytes[offset], bytes[offset + 1], offset);
                    offset += 2;
                    break;
                }
            default:
                {
                    if ((ch >> 3) == -2) {
                        int c2 = bytes[offset];
                        int c3 = bytes[offset + 1];
                        int c4 = bytes[offset + 2];
                        ch = ((ch << 18) ^ (c2 << 12) ^ (c3 << 6) ^ (c4 ^ (((byte) 0xF0 << 18) ^ ((byte) 0x80 << 12) ^ ((byte) 0x80 << 6) ^ ((byte) 0x80 << 0))));
                        offset += 3;
                        break;
                    }
                    /* 10xx xxxx,  1111 xxxx */
                    throw new JSONException("malformed input around byte " + offset);
                }
        }
        this.ch = (char) ch;
        this.offset = offset;
    }

    static int char2_utf8(int ch, int char2, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int char2_utf8(int ch, int char2, int char3, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void char2_utf8(byte[] bytes, int offset, int c, char[] chars, int charPos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfMatch(char e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfComma() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfArrayStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfArrayEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfInfinity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nextIfObjectStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfObjectEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void nextWithoutComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readFieldNameHashCodeUnquote() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int getRawInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long getRawLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName8Match2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName8Match1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName8Match0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match3() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match4(byte c4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match5(int name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match6(int name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match7(int name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match8(int name1, byte c8) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match9(long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match10(long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match11(long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match12(long name1, byte name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match13(long name1, int name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match14(long name1, int name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match15(long name1, int name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match16(long name1, int name2, byte name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match17(long name1, long name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match18(long name1, long name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match19(long name1, long name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match20(long name1, long name2, byte name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match21(long name1, long name2, int name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match22(long name1, long name2, int name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match23(long name1, long name2, int name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match24(long name1, long name2, int name3, byte name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match25(long name1, long name2, long name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match26(long name1, long name2, long name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match27(long name1, long name2, long name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match28(long name1, long name2, long name3, byte c29) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match29(long name1, long name2, long name3, int name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match30(long name1, long name2, long name3, int name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match31(long name1, long name2, long name3, int name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match32(long name1, long name2, long name3, int name4, byte c32) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match33(long name1, long name2, long name3, long name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match34(long name1, long name2, long name3, long name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match35(long name1, long name2, long name3, long name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match36(long name1, long name2, long name3, long name4, byte c36) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match37(long name1, long name2, long name3, long name4, int name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match38(long name1, long name2, long name3, long name4, int name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match39(long name1, long name2, long name3, long name4, int name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match40(long name1, long name2, long name3, long name4, int name5, byte c40) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match41(long name1, long name2, long name3, long name4, long name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match42(long name1, long name2, long name3, long name4, long name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName4Match43(long name1, long name2, long name3, long name4, long name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfValue4Match2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfValue4Match3() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfValue4Match4(byte c4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfValue4Match5(byte c4, byte c5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfValue4Match6(int name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfValue4Match7(int name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfValue4Match8(int name1, byte c8) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfValue4Match9(int name1, byte c8, byte c9) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfValue4Match10(long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfValue4Match11(long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readFieldNameHashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readFieldNameHashCode(int keySize, int min, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readFieldNameHashCodeE(int size0, int size1, int size3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected long readFieldNameHashCode0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readValueHashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long readValueHashCode0() {
        int ch = this.ch;
        if (ch != '"' && ch != '\'') {
            return -1;
        }
        final byte[] bytes = this.bytes;
        final int quote = ch;
        this.nameAscii = true;
        this.nameEscape = false;
        int offset = this.nameBegin = this.offset, end = this.end;
        long nameValue = 0;
        for (int i = 0; offset < end; offset++, i++) {
            ch = bytes[offset];
            if (ch == quote) {
                if (i == 0) {
                    nameValue = 0;
                    offset = this.nameBegin;
                    break;
                }
                this.nameLength = i;
                this.nameEnd = offset;
                offset++;
                break;
            }
            if (ch == '\\') {
                nameEscape = true;
                ch = bytes[++offset];
                switch(ch) {
                    case 'u':
                        {
                            ch = hexDigit4(bytes, offset + 1, end);
                            offset += 4;
                            break;
                        }
                    case 'x':
                        {
                            ch = char2(bytes[offset + 1], bytes[offset + 2]);
                            offset += 2;
                            break;
                        }
                    case '\\':
                    case '"':
                    default:
                        ch = char1(ch);
                        break;
                }
            } else if (ch == -61 || ch == -62) {
                ch = (char) (((ch & 0x1F) << 6) | (bytes[++offset] & 0x3F));
            }
            if (ch > 0xFF || ch < 0 || i >= 8 || (i == 0 && ch == 0)) {
                nameValue = 0;
                offset = this.nameBegin;
                break;
            }
            nameValue = (((long) ch) << (i << 3)) | nameValue;
        }
        long hashCode;
        if (nameValue != 0) {
            hashCode = nameValue;
        } else {
            hashCode = MAGIC_HASH_CODE;
            for (int i = 0; ; ++i) {
                ch = bytes[offset];
                if (ch == '\\') {
                    nameEscape = true;
                    ch = bytes[++offset];
                    switch(ch) {
                        case 'u':
                            {
                                ch = hexDigit4(bytes, offset + 1, end);
                                offset += 4;
                                break;
                            }
                        case 'x':
                            {
                                ch = char2(bytes[offset + 1], bytes[offset + 2]);
                                offset += 2;
                                break;
                            }
                        case '\\':
                        case '"':
                        default:
                            ch = char1(ch);
                            break;
                    }
                    offset++;
                    hashCode ^= ch;
                    hashCode *= MAGIC_PRIME;
                    continue;
                }
                if (ch == '"') {
                    this.nameLength = i;
                    this.nameEnd = offset;
                    offset++;
                    break;
                }
                if (ch >= 0) {
                    offset++;
                } else {
                    switch((ch & 0xFF) >> 4) {
                        case 12:
                        case 13:
                            {
                                /* 110x xxxx   10xx xxxx*/
                                ch = char2_utf8(ch, bytes[offset + 1], offset);
                                offset += 2;
                                nameAscii = false;
                                break;
                            }
                        case 14:
                            {
                                ch = char2_utf8(ch, bytes[offset + 1], bytes[offset + 2], offset);
                                offset += 3;
                                nameAscii = false;
                                break;
                            }
                        default:
                            /* 10xx xxxx,  1111 xxxx */
                            if ((ch >> 3) == -2) {
                                offset++;
                                int c2 = bytes[offset++];
                                int c3 = bytes[offset++];
                                int c4 = bytes[offset++];
                                int uc = ((ch << 18) ^ (c2 << 12) ^ (c3 << 6) ^ (c4 ^ (((byte) 0xF0 << 18) ^ ((byte) 0x80 << 12) ^ ((byte) 0x80 << 6) ^ ((byte) 0x80))));
                                if (// isMalformed4
                                ((c2 & 0xc0) != 0x80 || (c3 & 0xc0) != 0x80 || (c4 & 0xc0) != 0x80) || // shortest form check
                                !// !Character.isSupplementaryCodePoint(uc)
                                (uc >= 0x010000 && uc < 0X10FFFF + 1)) {
                                    throw new JSONException("malformed input around byte " + offset);
                                } else {
                                    // Character.highSurrogate(uc);
                                    char x1 = (char) ((uc >>> 10) + ('\uD800' - (0x010000 >>> 10)));
                                    // Character.lowSurrogate(uc);
                                    char x2 = (char) ((uc & 0x3ff) + '\uDC00');
                                    hashCode ^= x1;
                                    hashCode *= MAGIC_PRIME;
                                    hashCode ^= x2;
                                    hashCode *= MAGIC_PRIME;
                                    i++;
                                }
                                continue;
                            }
                            throw new JSONException("malformed input around byte " + offset);
                    }
                }
                hashCode ^= ch;
                hashCode *= MAGIC_PRIME;
            }
        }
        ch = offset == end ? EOI : bytes[offset++];
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            ch = offset == end ? EOI : bytes[offset++];
        }
        if (comma = (ch == ',')) {
            ch = offset == end ? EOI : bytes[offset++];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                ch = offset == end ? EOI : bytes[offset++];
            }
        }
        this.offset = offset;
        this.ch = (char) ch;
        return hashCode;
    }

    @Override
    public long getNameHashCodeLCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final String getLatin1String(int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String readFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int readInt32Value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Integer readInt32() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long readInt64Value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Long readInt64() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final double readDoubleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final float readFloatValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void readString(ValueConsumer consumer, boolean quoted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void readString0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean skipName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int skipName(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int end) {
        int quote = jsonReader.ch;
        if (jsonReader.checkNameBegin(quote)) {
            return jsonReader.offset;
        }
        int index = IOUtils.indexOfQuote(bytes, quote, offset, end);
        if (index == -1) {
            throw jsonReader.error("invalid escape character EOI");
        }
        int ch;
        int slashIndex = indexOfSlash(jsonReader, bytes, offset, end);
        if (slashIndex == -1 || slashIndex > index) {
            offset = index + 1;
            ch = offset == end ? EOI : bytes[offset++];
        } else {
            offset = skipStringEscaped(jsonReader, bytes, slashIndex, quote);
            ch = offset == end ? EOI : bytes[offset++];
        }
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            ch = offset == end ? EOI : bytes[offset++];
        }
        if (ch != ':') {
            throw syntaxError(ch);
        }
        ch = offset == end ? EOI : bytes[offset++];
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            ch = offset == end ? EOI : bytes[offset++];
        }
        jsonReader.ch = (char) ch;
        return offset;
    }

    private static int skipNumber(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int end, boolean allowColon) {
        int ch = jsonReader.ch;
        if (ch == '-' || ch == '+') {
            if (offset < end) {
                ch = bytes[offset++];
            } else {
                throw jsonReader.error();
            }
        }
        boolean dot = ch == '.';
        boolean num = false;
        if (!dot && (ch >= '0' && ch <= '9')) {
            num = true;
            for (; offset < end; offset++) {
                if ((ch = bytes[offset]) < '0' || ch > '9') {
                    break;
                }
            }
            ch = offset == end ? EOI : bytes[offset++];
        }
        if (num && (ch == 'L' | ch == 'F' | ch == 'D' | ch == 'B' | ch == 'S')) {
            ch = bytes[offset++];
        } else {
            boolean small = false;
            if (ch == '.') {
                small = true;
                for (; offset < end; offset++) {
                    if ((ch = bytes[offset]) < '0' || ch > '9') {
                        break;
                    }
                }
                ch = offset == end ? EOI : bytes[offset++];
            }
            if (!num && !small) {
                throw numberError(offset, ch);
            }
            if (ch == 'e' || ch == 'E') {
                ch = bytes[offset++];
                boolean eSign = false;
                if (ch == '+' || ch == '-') {
                    eSign = true;
                    if (offset < end) {
                        ch = bytes[offset++];
                    } else {
                        throw numberError(offset, ch);
                    }
                }
                if (ch >= '0' && ch <= '9') {
                    for (; offset < end; offset++) {
                        if ((ch = bytes[offset]) < '0' || ch > '9') {
                            break;
                        }
                    }
                    ch = offset == end ? EOI : bytes[offset++];
                } else if (eSign) {
                    throw numberError(offset, ch);
                }
            }
            if (ch == 'F' || ch == 'D') {
                ch = offset == end ? EOI : bytes[offset++];
            }
        }
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            ch = offset == end ? EOI : bytes[offset++];
        }
        boolean comma = false;
        if (ch == ',') {
            comma = true;
            ch = offset == end ? EOI : bytes[offset++];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                ch = offset == end ? EOI : bytes[offset++];
            }
            if ((ch == '}' || ch == ']' || ch == EOI)) {
                throw jsonReader.error(offset, ch);
            }
        } else if (ch != '}' && ch != ']' && ch != EOI && !(allowColon && ch == ':')) {
            throw jsonReader.error(offset, ch);
        }
        jsonReader.comma = comma;
        jsonReader.ch = (char) ch;
        return offset;
    }

    private static int skipString(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int end) {
        int ch = jsonReader.ch;
        int quote = ch;
        int quoteIndex = IOUtils.indexOfQuote(bytes, quote, offset, end);
        int slashIndex;
        if (quoteIndex != -1) {
            for (; ; ) {
                slashIndex = indexOfSlash(jsonReader, bytes, offset, end);
                if (slashIndex == -1 || slashIndex > quoteIndex) {
                    offset = quoteIndex + 1;
                    ch = offset == end ? EOI : bytes[offset++];
                    break;
                } else {
                    ch = bytes[slashIndex + 1];
                    if (ch == 'u') {
                        offset = slashIndex + 6;
                    } else if (ch == 'x') {
                        offset = slashIndex + 4;
                    } else {
                        if (ch != '\\' && ch != '"' && ch != 'n') {
                            jsonReader.char1(ch);
                        }
                        offset = slashIndex + 2;
                    }
                    if (offset > quoteIndex) {
                        quoteIndex = IOUtils.indexOfQuote(bytes, quote, offset, end);
                        if (quoteIndex == -1) {
                            break;
                        }
                    }
                }
            }
        }
        if (quoteIndex == -1) {
            throw jsonReader.error("invalid escape character EOI");
        }
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            ch = offset == end ? EOI : bytes[offset++];
        }
        boolean comma = false;
        if (ch == ',') {
            comma = true;
            ch = offset == end ? EOI : bytes[offset++];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                ch = offset == end ? EOI : bytes[offset++];
            }
            if ((ch == '}' || ch == ']' || ch == EOI)) {
                throw jsonReader.error(offset, ch);
            }
        } else if (ch != '}' && ch != ']' && ch != EOI) {
            throw jsonReader.error(offset, ch);
        }
        jsonReader.comma = comma;
        jsonReader.ch = (char) ch;
        return offset;
    }

    private static int skipStringEscaped(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int quote) {
        int ch = '\\';
        offset++;
        for (; ; ) {
            if (ch == '\\') {
                ch = bytes[offset++];
                if (ch == 'u') {
                    offset += 4;
                } else if (ch == 'x') {
                    offset += 2;
                } else if (ch != '\\' && ch != '"') {
                    jsonReader.char1(ch);
                }
                ch = bytes[offset++];
                continue;
            }
            if (ch == quote) {
                return offset;
            }
            ch = bytes[offset++];
        }
    }

    private static int skipObject(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int end) {
        offset = next(jsonReader, bytes, offset, end);
        for (int i = 0; ; ++i) {
            if (jsonReader.ch == '}') {
                break;
            }
            if (i != 0 && !jsonReader.comma) {
                throw jsonReader.valueError();
            }
            char ch = jsonReader.ch;
            if ((ch >= '0' && ch <= '9') || ch == '-' || ch == '+') {
                jsonReader.comma = false;
                offset = skipNumber(jsonReader, bytes, offset, end, true);
                ch = jsonReader.ch;
                // skip colon
                if (ch == ':') {
                    ch = offset == end ? EOI : (char) bytes[offset++];
                    while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                        ch = offset == end ? EOI : (char) bytes[offset++];
                    }
                    jsonReader.ch = ch;
                }
            } else {
                offset = skipName(jsonReader, bytes, offset, end);
            }
            offset = skipValue(jsonReader, bytes, offset, end);
        }
        int ch = offset == end ? EOI : bytes[offset++];
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            ch = offset == end ? EOI : bytes[offset++];
        }
        boolean comma = false;
        if (ch == ',') {
            comma = true;
            ch = offset == end ? EOI : bytes[offset++];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                ch = offset == end ? EOI : bytes[offset++];
            }
            if ((ch == '}' || ch == ']' || ch == EOI)) {
                throw jsonReader.error(offset, ch);
            }
        } else if (ch != '}' && ch != ']' && ch != EOI) {
            throw jsonReader.error(offset, ch);
        }
        jsonReader.comma = comma;
        jsonReader.ch = (char) ch;
        return offset;
    }

    public static int next(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int skipArray(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int end) {
        offset = next(jsonReader, bytes, offset, end);
        for (int i = 0; ; ++i) {
            if (jsonReader.ch == ']') {
                break;
            }
            if (i != 0 && !jsonReader.comma) {
                throw jsonReader.valueError();
            }
            offset = skipValue(jsonReader, bytes, offset, end);
        }
        int ch = offset == end ? EOI : bytes[offset++];
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            ch = offset == end ? EOI : bytes[offset++];
        }
        boolean comma = false;
        if (ch == ',') {
            comma = true;
            ch = offset == end ? EOI : bytes[offset++];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                ch = offset == end ? EOI : bytes[offset++];
            }
        }
        if (!comma && ch != '}' && ch != ']' && ch != EOI) {
            throw jsonReader.error(offset, ch);
        }
        if (comma && (ch == '}' || ch == ']' || ch == EOI)) {
            throw jsonReader.error(offset, ch);
        }
        jsonReader.comma = comma;
        jsonReader.ch = (char) ch;
        return offset;
    }

    private static int skipFalse(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int end) {
        if (offset + 4 > end || IOUtils.notALSE(bytes, offset)) {
            throw jsonReader.error();
        }
        offset += 4;
        int ch = offset == end ? EOI : bytes[offset++];
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            ch = offset == end ? EOI : bytes[offset++];
        }
        boolean comma = false;
        if (ch == ',') {
            comma = true;
            ch = offset == end ? EOI : bytes[offset++];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                ch = offset == end ? EOI : bytes[offset++];
            }
            if ((ch == '}' || ch == ']' || ch == EOI)) {
                throw jsonReader.error(offset, ch);
            }
        } else if (ch != '}' && ch != ']' && ch != EOI) {
            throw jsonReader.error(offset, ch);
        }
        jsonReader.comma = comma;
        jsonReader.ch = (char) ch;
        return offset;
    }

    private static int skipTrue(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int end) {
        if (offset + 3 > end || IOUtils.notTRUE(bytes, offset - 1)) {
            throw jsonReader.error();
        }
        offset += 3;
        int ch = offset == end ? EOI : bytes[offset++];
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            ch = offset == end ? EOI : bytes[offset++];
        }
        boolean comma = false;
        if (ch == ',') {
            comma = true;
            ch = offset == end ? EOI : bytes[offset++];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                ch = offset == end ? EOI : bytes[offset++];
            }
            if ((ch == '}' || ch == ']' || ch == EOI)) {
                throw jsonReader.error(offset, ch);
            }
        } else if (ch != '}' && ch != ']' && ch != EOI) {
            throw jsonReader.error(offset, ch);
        }
        jsonReader.comma = comma;
        jsonReader.ch = (char) ch;
        return offset;
    }

    private static int skipNull(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int end) {
        if (offset + 3 > end || IOUtils.notNULL(bytes, offset - 1)) {
            throw jsonReader.error();
        }
        offset += 3;
        int ch = offset == end ? EOI : bytes[offset++];
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            ch = offset == end ? EOI : bytes[offset++];
        }
        boolean comma = false;
        if (ch == ',') {
            comma = true;
            ch = offset == end ? EOI : bytes[offset++];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                ch = offset == end ? EOI : bytes[offset++];
            }
            if ((ch == '}' || ch == ']' || ch == EOI)) {
                throw jsonReader.error(offset, ch);
            }
        } else if (ch != '}' && ch != ']' && ch != EOI) {
            throw jsonReader.error(offset, ch);
        }
        jsonReader.comma = comma;
        jsonReader.ch = (char) ch;
        return offset;
    }

    private static int skipSet(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int end) {
        if (nextIfSet(jsonReader, bytes, offset, end)) {
            return skipArray(jsonReader, bytes, jsonReader.offset, end);
        } else {
            throw jsonReader.error();
        }
    }

    private static boolean nextIfSet(JSONReaderUTF8 jsonReader, byte[] chars, int offset, int end) {
        if (offset + 1 < end && chars[offset] == 'e' && chars[offset + 1] == 't') {
            offset += 2;
            int ch = offset == end ? EOI : chars[offset++];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                ch = offset == end ? EOI : chars[offset++];
            }
            jsonReader.offset = offset;
            jsonReader.ch = (char) ch;
            return true;
        }
        return false;
    }

    private static int skipValue(JSONReaderUTF8 jsonReader, byte[] bytes, int offset, int end) {
        switch(jsonReader.ch) {
            case 't':
                return skipTrue(jsonReader, bytes, offset, end);
            case 'f':
                return skipFalse(jsonReader, bytes, offset, end);
            case 'n':
                return skipNull(jsonReader, bytes, offset, end);
            case '"':
            case '\'':
                return skipString(jsonReader, bytes, offset, end);
            case '{':
                return skipObject(jsonReader, bytes, offset, end);
            case '[':
                return skipArray(jsonReader, bytes, offset, end);
            case 'S':
                return skipSet(jsonReader, bytes, offset, end);
            default:
                return skipNumber(jsonReader, bytes, offset, end, false);
        }
    }

    @Override
    public final void skipValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String getString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void skipComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsSlashOrQuote(long v, long quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int indexOf(long v, int quote) {
        for (int i = 0; i < 8; ++i) {
            if (((byte) v) == quote) {
                return i;
            }
            v >>>= 8;
        }
        return -1;
    }

    private static char[] ensureCapacity(char[] strBuf, int minCapacity) {
        return Arrays.copyOf(strBuf, newCapacity(minCapacity, strBuf.length));
    }

    public String readString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void readNumber0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void readNumber(ValueConsumer consumer, boolean quoted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean readIfNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Date readNullOrNewDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void readNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final double readNaN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int getStringLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final LocalDate readLocalDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LocalDate readLocalDate0(int offset, byte[] bytes, char quote) {
        int nextQuoteOffset = -1;
        for (int i = offset, end = Math.min(i + 17, this.end); i < end; ++i) {
            if (bytes[i] == quote) {
                nextQuoteOffset = i;
            }
        }
        if (nextQuoteOffset != -1 && nextQuoteOffset - offset > 10 && bytes[nextQuoteOffset - 6] == '-' && bytes[nextQuoteOffset - 3] == '-') {
            int year = TypeUtils.parseInt(bytes, offset, nextQuoteOffset - offset - 6);
            int month = IOUtils.digit2(bytes, nextQuoteOffset - 5);
            int dayOfMonth = IOUtils.digit2(bytes, nextQuoteOffset - 2);
            LocalDate localDate = year == 0 && month == 0 && dayOfMonth == 0 ? null : LocalDate.of(year, month, dayOfMonth);
            this.offset = nextQuoteOffset + 1;
            next();
            if (comma = (this.ch == ',')) {
                next();
            }
            return localDate;
        }
        return null;
    }

    private static boolean isDateTImeSpace(byte c) {
        return c == 'T' || c == ' ';
    }

    public final OffsetDateTime readOffsetDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final OffsetTime readOffsetTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final ZonedDateTime readZonedDateTimeX(int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final LocalDate readLocalDate8() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final LocalDate readLocalDate9() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final LocalDate readLocalDate10() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDate readLocalDate11() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTime17() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalTime readLocalTime5() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalTime readLocalTime6() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalTime readLocalTime7() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalTime readLocalTime8() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalTime readLocalTime9() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalTime readLocalTime10() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalTime readLocalTime11() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalTime readLocalTime12() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalTime readLocalTime15() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalTime readLocalTime18() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTime12() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTime14() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTime16() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTime18() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTime19() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTime20() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long readMillis19() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTimeX(int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final BigDecimal readBigDecimal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final UUID readUUID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static UUID readUUID32(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static UUID readUUID36(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long parse4Nibbles(byte[] bytes, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String readPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfNullOrEmptyString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfMatchIdent(char c0, char c1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfMatchIdent(char c0, char c1, char c2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfMatchIdent(char c0, char c1, char c2, char c3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfMatchIdent(char c0, char c1, char c2, char c3, char c4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfMatchIdent(char c0, char c1, char c2, char c3, char c4, char c5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final byte[] readHex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean isReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isReference0(byte[] bytes, int offset, int end, int quote) {
        int ch;
        offset += 6;
        ch = bytes[offset];
        while (ch >= 0 && ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            offset++;
            if (offset >= end) {
                return false;
            }
            ch = bytes[offset];
        }
        if (ch != ':' || offset + 1 >= end) {
            return false;
        }
        ch = bytes[++offset];
        while (ch >= 0 && ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            offset++;
            if (offset >= end) {
                return false;
            }
            ch = bytes[offset];
        }
        if (ch != quote || (offset + 1 < end && (ch = bytes[offset + 1]) != '$' && ch != '.' && ch != '@')) {
            return false;
        }
        this.referenceBegin = offset;
        return true;
    }

    @Override
    public final String readReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean readBoolValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean readBoolValue0() {
        wasNull = false;
        boolean val;
        final byte[] bytes = this.bytes;
        int offset = this.offset;
        int ch = this.ch;
        if (ch == 't' && offset + 2 < bytes.length && bytes[offset] == 'r' && bytes[offset + 1] == 'u' && bytes[offset + 2] == 'e') {
            offset += 3;
            val = true;
        } else if (ch == 'f' && offset + 3 < end && isALSE(bytes, offset)) {
            offset += 4;
            val = false;
        } else if (ch == '-' || (ch >= '0' && ch <= '9')) {
            readNumber();
            if (valueType == JSON_TYPE_INT) {
                if ((context.features & Feature.NonZeroNumberCastToBooleanAsTrue.mask) != 0) {
                    return mag0 != 0 || mag1 != 0 || mag2 != 0 || mag3 != 0;
                } else {
                    return mag0 == 0 && mag1 == 0 && mag2 == 0 && mag3 == 1;
                }
            }
            return false;
        } else if (ch == 'n' && offset + 2 < bytes.length && bytes[offset] == 'u' && bytes[offset + 1] == 'l' && bytes[offset + 2] == 'l') {
            if ((context.features & Feature.ErrorOnNullForPrimitives.mask) != 0) {
                throw new JSONException(info("boolean value not support input null"));
            }
            wasNull = true;
            offset += 3;
            val = false;
        } else if (ch == '"' || ch == '\'') {
            if (offset + 1 < bytes.length && bytes[offset + 1] == ch) {
                byte c0 = bytes[offset];
                offset += 2;
                if (c0 == '0' || c0 == 'N') {
                    val = false;
                } else if (c0 == '1' || c0 == 'Y') {
                    val = true;
                } else {
                    throw new JSONException("can not convert to boolean : " + c0);
                }
            } else {
                String str = readString();
                if ("true".equalsIgnoreCase(str)) {
                    return true;
                }
                if ("false".equalsIgnoreCase(str)) {
                    return false;
                }
                if (str.isEmpty() || "null".equalsIgnoreCase(str)) {
                    wasNull = true;
                    return false;
                }
                throw new JSONException("can not convert to boolean : " + str);
            }
        } else if (ch == '[') {
            next();
            val = readBoolValue();
            if (!nextIfMatch(']')) {
                throw new JSONException("not closed square brackets, expect ] but found : " + (char) ch);
            }
            return val;
        } else {
            throw new JSONException("syntax error : " + ch);
        }
        ch = offset == end ? EOI : (char) bytes[offset++];
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            ch = offset >= end ? EOI : bytes[offset++];
        }
        if (comma = (ch == ',')) {
            ch = offset >= end ? EOI : bytes[offset++];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                ch = offset >= end ? EOI : bytes[offset++];
            }
        }
        this.offset = offset;
        this.ch = (char) ch;
        return val;
    }

    public final byte[] readBase64() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final String info(String message, int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String info(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReaderUTF8 of(byte[] bytes, int off, int len, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
