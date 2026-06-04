package com.alibaba.fastjson2;

import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
import static com.alibaba.fastjson2.JSONFactory.*;
import static com.alibaba.fastjson2.util.IOUtils.*;
import static com.alibaba.fastjson2.util.JDKUtils.*;

final class JSONReaderUTF16 extends JSONReader {

    static final long CHAR_MASK = BIG_ENDIAN ? 0x00ff00ff00ff00ffL : 0xff00ff00ff00ff00L;

    protected final String str;

    protected final char[] chars;

    protected final int length;

    protected final int start;

    protected final int end;

    private int nameBegin;

    private int nameEnd;

    private int nameLength;

    private int referenceBegin;

    private Closeable input;

    private int cacheIndex = -1;

    private char[] strBuf;

    JSONReaderUTF16(Context ctx, byte[] bytes, int offset, int length) {
        super(ctx, false, false);
        this.str = null;
        this.chars = new char[length / 2];
        int j = 0;
        int bytesEnd = offset + length;
        for (int i = offset; i < bytesEnd; i += 2, ++j) {
            byte c0 = bytes[i];
            byte c1 = bytes[i + 1];
            chars[j] = (char) ((c1 & 0xff) | ((c0 & 0xff) << 8));
        }
        this.start = offset;
        this.end = this.length = j;
        // inline next();
        {
            if (this.offset >= end) {
                ch = EOI;
                return;
            }
            ch = chars[this.offset];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                this.offset++;
                if (this.offset >= length) {
                    ch = EOI;
                    return;
                }
                ch = chars[this.offset];
            }
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                this.offset++;
                if (this.offset >= length) {
                    ch = EOI;
                    return;
                }
                ch = chars[this.offset];
            }
            this.offset++;
        }
        if (ch == '\uFFFE' || ch == '\uFEFF') {
            next();
        }
        if (ch == '/') {
            skipComment();
        }
    }

    JSONReaderUTF16(Context ctx, Reader input) {
        super(ctx, false, false);
        this.input = input;
        cacheIndex = System.identityHashCode(Thread.currentThread()) & (CACHE_ITEMS.length - 1);
        final CacheItem cacheItem = CACHE_ITEMS[cacheIndex];
        char[] chars = CHARS_UPDATER.getAndSet(cacheItem, null);
        if (chars == null) {
            chars = new char[8192];
        }
        int off = 0;
        try {
            for (; ; ) {
                int n = input.read(chars, off, chars.length - off);
                if (n == -1) {
                    break;
                }
                off += n;
                if (off == chars.length) {
                    int oldCapacity = chars.length;
                    int newCapacity = oldCapacity + (oldCapacity >> 1);
                    chars = Arrays.copyOf(chars, newCapacity);
                }
            }
        } catch (IOException ioe) {
            throw new JSONException("read error", ioe);
        }
        this.str = null;
        this.chars = chars;
        this.offset = 0;
        this.length = off;
        this.start = 0;
        this.end = length;
        // inline next();
        {
            if (this.offset >= end) {
                ch = EOI;
                return;
            }
            ch = chars[this.offset];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                this.offset++;
                if (this.offset >= length) {
                    ch = EOI;
                    return;
                }
                ch = chars[this.offset];
            }
            this.offset++;
        }
        if (ch == '\uFFFE' || ch == '\uFEFF') {
            next();
        }
        if (this.ch == '/') {
            skipComment();
        }
    }

    JSONReaderUTF16(Context ctx, String str, int offset, int length) {
        super(ctx, false, false);
        cacheIndex = System.identityHashCode(Thread.currentThread()) & (CACHE_ITEMS.length - 1);
        final CacheItem cacheItem = CACHE_ITEMS[cacheIndex];
        char[] chars = CHARS_UPDATER.getAndSet(cacheItem, null);
        if (chars == null || chars.length < length) {
            chars = new char[Math.max(length, 8192)];
        }
        str.getChars(offset, offset + length, chars, 0);
        this.str = offset == 0 ? str : null;
        this.chars = chars;
        this.offset = 0;
        this.length = length;
        this.start = 0;
        this.end = this.length;
        // inline next();
        {
            if (this.offset >= end) {
                ch = EOI;
                return;
            }
            ch = chars[this.offset];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                this.offset++;
                if (this.offset >= this.length) {
                    ch = EOI;
                    return;
                }
                ch = chars[this.offset];
            }
            this.offset++;
        }
        if (ch == '\uFFFE' || ch == '\uFEFF') {
            next();
        }
        if (this.ch == '/') {
            skipComment();
        }
    }

    JSONReaderUTF16(Context ctx, String str, char[] chars, int offset, int length) {
        super(ctx, false, false);
        this.str = str;
        this.chars = chars;
        this.offset = offset;
        this.length = length;
        this.start = offset;
        this.end = offset + length;
        // inline next();
        {
            if (this.offset >= end) {
                ch = EOI;
                return;
            }
            ch = chars[this.offset];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                this.offset++;
                if (this.offset >= length) {
                    ch = EOI;
                    return;
                }
                ch = chars[this.offset];
            }
            this.offset++;
        }
        if (ch == '\uFFFE' || ch == '\uFEFF') {
            next();
        }
        if (this.ch == '/') {
            skipComment();
        }
    }

    JSONReaderUTF16(Context ctx, InputStream input) {
        super(ctx, false, false);
        this.input = input;
        final int cacheIndex = System.identityHashCode(Thread.currentThread()) & (CACHE_ITEMS.length - 1);
        final CacheItem cacheItem = CACHE_ITEMS[cacheIndex];
        byte[] bytes = BYTES_UPDATER.getAndSet(cacheItem, null);
        int bufferSize = ctx.bufferSize;
        if (bytes == null) {
            bytes = new byte[bufferSize];
        }
        char[] chars;
        try {
            int off = 0;
            for (; ; ) {
                int n = input.read(bytes, off, bytes.length - off);
                if (n == -1) {
                    break;
                }
                off += n;
                if (off == bytes.length) {
                    bytes = Arrays.copyOf(bytes, bytes.length + bufferSize);
                }
            }
            if (off % 2 == 1) {
                throw new JSONException("illegal input utf16 bytes, length " + off);
            }
            chars = new char[off / 2];
            for (int i = 0, j = 0; i < off; i += 2, ++j) {
                byte c0 = bytes[i];
                byte c1 = bytes[i + 1];
                chars[j] = (char) ((c1 & 0xff) | ((c0 & 0xff) << 8));
            }
        } catch (IOException ioe) {
            throw new JSONException("read error", ioe);
        } finally {
            BYTES_UPDATER.lazySet(cacheItem, bytes);
        }
        int length = chars.length;
        this.str = null;
        this.chars = chars;
        this.offset = 0;
        this.length = length;
        this.start = 0;
        this.end = length;
        if (end == 0) {
            ch = EOI;
            return;
        }
        int offset = 0;
        char ch = chars[offset];
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            offset++;
            if (offset >= length) {
                this.ch = EOI;
                return;
            }
            ch = chars[offset];
        }
        this.ch = ch;
        this.offset++;
        if (ch == '\uFFFE' || ch == '\uFEFF') {
            next();
        }
        if (this.ch == '/') {
            skipComment();
        }
    }

    @Override
    public final byte[] readHex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean isReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isReference0(char[] chars, int offset, int end, char quote) {
        char ch;
        offset += 6;
        ch = chars[offset];
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            offset++;
            if (offset >= end) {
                return false;
            }
            ch = chars[offset];
        }
        if (ch != ':' || offset + 1 >= end) {
            return false;
        }
        ch = chars[++offset];
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            offset++;
            if (offset >= end) {
                return false;
            }
            ch = chars[offset];
        }
        if (ch != quote || (offset + 1 < end && (ch = chars[offset + 1]) != '$' && ch != '.' && ch != '@')) {
            return false;
        }
        this.referenceBegin = offset;
        return true;
    }

    @Override
    public final String readReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfMatch(char m) {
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
    public final boolean nextIfNullOrEmptyString() {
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
    public final boolean nextIfSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfInfinity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean nextIfObjectStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean nextIfObjectEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void nextWithoutComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long readFieldNameHashCodeUnquote() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long readFieldNameHashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long readFieldNameHashCode(int keySize, int min, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readFieldNameHashCodeE(int size0, int size1, int size3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final long readFieldNameHashCode0() {
        final char[] chars = this.chars;
        char ch = this.ch;
        if (ch == '/') {
            skipComment();
            ch = this.ch;
        }
        if (ch == '\'' && ((context.features & Feature.DisableSingleQuote.mask) != 0)) {
            throw notSupportName();
        }
        if (ch != '"' && ch != '\'') {
            if ((context.features & Feature.AllowUnQuotedFieldNames.mask) != 0 && isFirstIdentifier(ch)) {
                return readFieldNameHashCodeUnquote();
            }
            if (ch == '}' || nextIfNull()) {
                return -1;
            }
            String errorMsg;
            if (ch == '[' && nameBegin > 0) {
                errorMsg = "illegal fieldName input " + ch + ", previous fieldName " + getFieldName();
            } else {
                errorMsg = "illegal fieldName input" + ch;
            }
            throw new JSONException(info(errorMsg));
        }
        final char quote = ch;
        this.stringValue = null;
        this.nameEscape = false;
        int offset = this.nameBegin = this.offset, end = this.end;
        long nameValue = 0;
        if (offset + 9 < end) {
            char c0 = chars[offset];
            char c1 = chars[offset + 1];
            char c2 = chars[offset + 2];
            char c3 = chars[offset + 3];
            char c4 = chars[offset + 4];
            char c5 = chars[offset + 5];
            char c6 = chars[offset + 6];
            char c7 = chars[offset + 7];
            char c8 = chars[offset + 8];
            if (c0 == quote) {
                nameValue = 0;
            } else if (c1 == quote && c0 != 0 && c0 != '\\' && c0 <= 0xFF) {
                nameValue = (byte) c0;
                this.nameLength = 1;
                this.nameEnd = offset + 1;
                offset += 2;
            } else if (c2 == quote && c0 != 0 && c0 != '\\' && c1 != '\\' && c0 <= 0xFF && c1 <= 0xFF) {
                nameValue = (((byte) c1) << 8) + c0;
                this.nameLength = 2;
                this.nameEnd = offset + 2;
                offset += 3;
            } else if (c3 == quote && c0 != 0 && c0 != '\\' && c1 != '\\' && c2 != '\\' && c0 <= 0xFF && c1 <= 0xFF && c2 <= 0xFF) {
                nameValue = (((byte) c2) << 16) + (c1 << 8) + c0;
                this.nameLength = 3;
                this.nameEnd = offset + 3;
                offset += 4;
            } else if (c4 == quote && c0 != 0 && c0 != '\\' && c1 != '\\' && c2 != '\\' && c3 != '\\' && c0 <= 0xFF && c1 <= 0xFF && c2 <= 0xFF && c3 <= 0xFF) {
                nameValue = (((byte) c3) << 24) + (c2 << 16) + (c1 << 8) + c0;
                this.nameLength = 4;
                this.nameEnd = offset + 4;
                offset += 5;
            } else if (c5 == quote && c0 != 0 && c0 != '\\' && c1 != '\\' && c2 != '\\' && c3 != '\\' && c4 != '\\' && c0 <= 0xFF && c1 <= 0xFF && c2 <= 0xFF && c3 <= 0xFF && c4 <= 0xFF) {
                nameValue = (((long) ((byte) c4)) << 32) + (((long) c3) << 24) + (((long) c2) << 16) + (((long) c1) << 8) + (long) c0;
                this.nameLength = 5;
                this.nameEnd = offset + 5;
                offset += 6;
            } else if (c6 == quote && c0 != 0 && c0 != '\\' && c1 != '\\' && c2 != '\\' && c3 != '\\' && c4 != '\\' && c5 != '\\' && c0 <= 0xFF && c1 <= 0xFF && c2 <= 0xFF && c3 <= 0xFF && c4 <= 0xFF && c5 <= 0xFF) {
                nameValue = (((long) ((byte) c5)) << 40) + (((long) c4) << 32) + (((long) c3) << 24) + (((long) c2) << 16) + (((long) c1) << 8) + (long) c0;
                this.nameLength = 6;
                this.nameEnd = offset + 6;
                offset += 7;
            } else if (c7 == quote && c0 != 0 && c0 != '\\' && c1 != '\\' && c2 != '\\' && c3 != '\\' && c4 != '\\' && c5 != '\\' && c6 != '\\' && c0 <= 0xFF && c1 <= 0xFF && c2 <= 0xFF && c3 <= 0xFF && c4 <= 0xFF && c5 <= 0xFF && c6 <= 0xFF) {
                nameValue = (((long) ((byte) c6)) << 48) + (((long) c5) << 40) + (((long) c4) << 32) + (((long) c3) << 24) + (((long) c2) << 16) + (((long) c1) << 8) + (long) c0;
                this.nameLength = 7;
                this.nameEnd = offset + 7;
                offset += 8;
            } else if (c8 == quote && c0 != 0 && c0 != '\\' && c1 != '\\' && c2 != '\\' && c3 != '\\' && c4 != '\\' && c5 != '\\' && c6 != '\\' && c7 != '\\' && c0 <= 0xFF && c1 <= 0xFF && c2 <= 0xFF && c3 <= 0xFF && c4 <= 0xFF && c5 <= 0xFF && c6 <= 0xFF && c7 <= 0xFF) {
                nameValue = (((long) ((byte) c7)) << 56) + (((long) c6) << 48) + (((long) c5) << 40) + (((long) c4) << 32) + (((long) c3) << 24) + (((long) c2) << 16) + (((long) c1) << 8) + (long) c0;
                this.nameLength = 8;
                this.nameEnd = offset + 8;
                offset += 9;
            }
        }
        if (nameValue == 0) {
            for (int i = 0; offset < end; offset++, i++) {
                char c = chars[offset];
                if (c == quote) {
                    if (i == 0) {
                        offset = this.nameBegin;
                        break;
                    }
                    this.nameLength = i;
                    this.nameEnd = offset;
                    offset++;
                    break;
                }
                if (c == '\\') {
                    nameEscape = true;
                    c = chars[++offset];
                    switch(c) {
                        case 'u':
                            {
                                c = (char) hexDigit4(chars, offset + 1, end);
                                offset += 4;
                                break;
                            }
                        case 'x':
                            {
                                c = char2(chars[offset + 1], chars[offset + 2]);
                                offset += 2;
                                break;
                            }
                        case '\\':
                        case '"':
                        default:
                            c = char1(c);
                            break;
                    }
                }
                if (c > 0xFF || i >= 8 || (i == 0 && c == 0)) {
                    nameValue = 0;
                    offset = this.nameBegin;
                    break;
                }
                switch(i) {
                    case 0:
                        nameValue = (byte) c;
                        break;
                    case 1:
                        nameValue = (((byte) c) << 8) + (nameValue & 0xFFL);
                        break;
                    case 2:
                        nameValue = (((byte) c) << 16) + (nameValue & 0xFFFFL);
                        break;
                    case 3:
                        nameValue = (((byte) c) << 24) + (nameValue & 0xFFFFFFL);
                        break;
                    case 4:
                        nameValue = (((long) (byte) c) << 32) + (nameValue & 0xFFFFFFFFL);
                        break;
                    case 5:
                        nameValue = (((long) (byte) c) << 40L) + (nameValue & 0xFFFFFFFFFFL);
                        break;
                    case 6:
                        nameValue = (((long) (byte) c) << 48L) + (nameValue & 0xFFFFFFFFFFFFL);
                        break;
                    case 7:
                        nameValue = (((long) (byte) c) << 56L) + (nameValue & 0xFFFFFFFFFFFFFFL);
                        break;
                    default:
                        break;
                }
            }
        }
        long hashCode;
        if (nameValue != 0) {
            hashCode = nameValue;
        } else {
            hashCode = Fnv.MAGIC_HASH_CODE;
            for (int i = 0; ; ++i) {
                char c = chars[offset];
                if (c == '\\') {
                    nameEscape = true;
                    c = chars[++offset];
                    switch(c) {
                        case 'u':
                            {
                                c = (char) hexDigit4(chars, offset + 1, end);
                                offset += 4;
                                break;
                            }
                        case 'x':
                            {
                                c = char2(chars[offset + 1], chars[offset + 2]);
                                offset += 2;
                                break;
                            }
                        case '\\':
                        case '"':
                        default:
                            c = char1(c);
                            break;
                    }
                    offset++;
                    hashCode ^= c;
                    hashCode *= Fnv.MAGIC_PRIME;
                    continue;
                }
                if (c == quote) {
                    this.nameLength = i;
                    this.nameEnd = offset;
                    offset++;
                    break;
                }
                offset++;
                hashCode ^= c;
                hashCode *= Fnv.MAGIC_PRIME;
            }
        }
        char c = offset == end ? EOI : chars[offset++];
        while (c <= ' ' && ((1L << c) & SPACE) != 0) {
            c = offset == end ? EOI : chars[offset++];
        }
        if (c != ':') {
            throw new JSONException(info("expect ':', but " + c));
        }
        c = offset == end ? EOI : chars[offset++];
        while (c <= ' ' && ((1L << c) & SPACE) != 0) {
            c = offset == end ? EOI : chars[offset++];
        }
        this.offset = offset;
        this.ch = c;
        return hashCode;
    }

    @Override
    public final long readValueHashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final long readValueHashCode0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long getNameHashCodeLCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String getFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String readFieldName() {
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

    public final long readInt64Value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Long readInt64() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double readDoubleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float readFloatValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String getString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void readString0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsSlashOrQuoteUTF16(long v, long quoteV) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int indexOf(long v, long quoteV) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int indexOf(long v, int quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String readString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private char char2(char[] chars, int offset, int end) {
        if (offset + 1 >= end) {
            throw error("invalid escape character EOI");
        }
        try {
            return char2(chars[offset], chars[offset + 1]);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw error("invalid escape character EOI");
        }
    }

    @Override
    public final boolean skipName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int skipName(JSONReaderUTF16 jsonReader, char[] chars, int offset, int end) {
        char quote = jsonReader.ch;
        if (jsonReader.checkNameBegin(quote)) {
            return jsonReader.offset;
        }
        for (; ; ) {
            char ch = chars[offset++];
            if (ch == '\\') {
                ch = chars[offset];
                offset += (ch == 'u' ? 5 : (ch == 'x' ? 3 : 1));
                continue;
            }
            if (ch == quote) {
                ch = offset == end ? EOI : chars[offset++];
                while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                    ch = offset == end ? EOI : chars[offset++];
                }
                if (ch != ':') {
                    throw syntaxError(ch);
                }
                ch = offset == end ? EOI : chars[offset++];
                while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                    ch = offset == end ? EOI : chars[offset++];
                }
                jsonReader.ch = ch;
                return offset;
            }
        }
    }

    private static int skipNumber(JSONReaderUTF16 jsonReader, char[] bytes, int offset, int end) {
        return skipNumber(jsonReader, bytes, offset, end, false);
    }

    private static int skipNumber(JSONReaderUTF16 jsonReader, char[] bytes, int offset, int end, boolean allowColon) {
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

    private static int skipString(JSONReaderUTF16 jsonReader, char[] chars, int offset, int end) {
        char quote = jsonReader.ch;
        char ch = offset == end ? EOI : chars[offset++];
        for (; ; ) {
            if (ch == '\\') {
                ch = chars[offset++];
                if (ch == 'u') {
                    offset += 4;
                } else if (ch == 'x') {
                    offset += 2;
                } else if (ch != '\\' && ch != '"') {
                    jsonReader.char1(ch);
                }
                ch = chars[offset++];
                continue;
            }
            if (ch == quote) {
                ch = offset == end ? EOI : chars[offset++];
                break;
            }
            ch = chars[offset++];
        }
        while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
            ch = offset == end ? EOI : chars[offset++];
        }
        boolean comma = false;
        if (ch == ',') {
            comma = true;
            ch = offset == end ? EOI : chars[offset++];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                ch = offset == end ? EOI : chars[offset++];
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

    private static int skipStringEscaped(JSONReaderUTF16 jsonReader, char[] bytes, int offset, int quote) {
        int ch = bytes[offset++];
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

    private static int skipObject(JSONReaderUTF16 jsonReader, char[] bytes, int offset, int end) {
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
                    ch = offset == end ? EOI : bytes[offset++];
                    while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                        ch = offset == end ? EOI : bytes[offset++];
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

    public static int next(JSONReaderUTF16 jsonReader, char[] bytes, int offset, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int skipArray(JSONReaderUTF16 jsonReader, char[] bytes, int offset, int end) {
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

    private static int skipFalse(JSONReaderUTF16 jsonReader, char[] bytes, int offset, int end) {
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

    private static int skipTrue(JSONReaderUTF16 jsonReader, char[] bytes, int offset, int end) {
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

    private static int skipNull(JSONReaderUTF16 jsonReader, char[] bytes, int offset, int end) {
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

    private static int skipSet(JSONReaderUTF16 jsonReader, char[] bytes, int offset, int end) {
        if (nextIfSet(jsonReader, bytes, offset, end)) {
            return skipArray(jsonReader, bytes, jsonReader.offset, end);
        } else {
            throw jsonReader.error();
        }
    }

    private static boolean nextIfSet(JSONReaderUTF16 jsonReader, char[] chars, int offset, int end) {
        if (offset + 1 < end && chars[offset] == 'e' && chars[offset + 1] == 't') {
            offset += 2;
            char ch = offset == end ? EOI : chars[offset++];
            while (ch <= ' ' && ((1L << ch) & SPACE) != 0) {
                ch = offset == end ? EOI : chars[offset++];
            }
            jsonReader.offset = offset;
            jsonReader.ch = ch;
            return true;
        }
        return false;
    }

    private static int skipValue(JSONReaderUTF16 jsonReader, char[] bytes, int offset, int end) {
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
                return skipNumber(jsonReader, bytes, offset, end);
        }
    }

    @Override
    public final void skipValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void skipComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void readNumber0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean readIfNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Date readNullOrNewDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean isNull() {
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

    public final BigDecimal readBigDecimal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final UUID readUUID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long parse4Nibbles(char[] chars, int offset) {
        byte[] ns = NIBBLES;
        char ch1 = chars[offset];
        char ch2 = chars[offset + 1];
        char ch3 = chars[offset + 2];
        char ch4 = chars[offset + 3];
        return (ch1 | ch2 | ch3 | ch4) > 0xff ? -1 : ns[ch1] << 12 | ns[ch2] << 8 | ns[ch3] << 4 | ns[ch4];
    }

    @Override
    public final int getStringLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTime14() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTime12() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTime16() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTime17() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final LocalDateTime readLocalDateTime18() {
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
    public final LocalDate readLocalDate11() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final LocalDate readLocalDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LocalDate readLocalDate0(int offset, char[] chars, char quote) {
        int nextQuoteOffset = -1;
        for (int i = offset, end = Math.min(i + 17, this.end); i < end; ++i) {
            if (chars[i] == quote) {
                nextQuoteOffset = i;
            }
        }
        if (nextQuoteOffset != -1 && nextQuoteOffset - offset > 10 && chars[nextQuoteOffset - 6] == '-' && chars[nextQuoteOffset - 3] == '-') {
            int year = TypeUtils.parseInt(chars, offset, nextQuoteOffset - offset - 6);
            int month = IOUtils.digit2(chars, nextQuoteOffset - 5);
            int dayOfMonth = IOUtils.digit2(chars, nextQuoteOffset - 2);
            LocalDate localDate = LocalDate.of(year, month, dayOfMonth);
            this.offset = nextQuoteOffset + 1;
            next();
            if (comma = (this.ch == ',')) {
                next();
            }
            return localDate;
        }
        return null;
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
    public final String readPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean readBoolValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String info(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int getRawInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int getInt(char[] chars, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final long getRawLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long getLong(char[] chars, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName8Match0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName8Match1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfName8Match2() {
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
}
