package com.alibaba.fastjson2;

import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import static com.alibaba.fastjson2.JSONFactory.*;
import static com.alibaba.fastjson2.util.IOUtils.hexDigit4;
import static com.alibaba.fastjson2.util.JDKUtils.*;

final class JSONReaderASCII extends JSONReaderUTF8 {

    final String str;

    JSONReaderASCII(Context ctx, String str, byte[] bytes, int offset, int length) {
        super(ctx, bytes, offset, length);
        this.str = str;
        nameAscii = true;
    }

    JSONReaderASCII(Context ctx, InputStream is) {
        super(ctx, is);
        nameAscii = true;
        str = null;
    }

    @Override
    public final void next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean nextIfObjectStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean nextIfNullOrEmptyString() {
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

    @Override
    public final long readFieldNameHashCodeUnquote() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long readValueHashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final long readValueHashCode0() {
        int ch = this.ch;
        if (ch != '"' && ch != '\'') {
            return -1;
        }
        final byte[] bytes = this.bytes;
        final int quote = ch;
        this.nameAscii = true;
        this.nameEscape = false;
        int offset = this.nameBegin = this.offset;
        long nameValue = 0;
        for (int i = 0; offset < end; offset++, i++) {
            ch = bytes[offset] & 0xff;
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
            hashCode = Fnv.MAGIC_HASH_CODE;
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
                    hashCode *= Fnv.MAGIC_PRIME;
                    continue;
                }
                if (ch == '"') {
                    this.nameLength = i;
                    this.nameEnd = offset;
                    offset++;
                    break;
                }
                offset++;
                hashCode ^= ch;
                hashCode *= Fnv.MAGIC_PRIME;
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
        this.ch = (char) (ch & 0xFF);
        return hashCode;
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
    public final String readString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected final void readString0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final String readEscaped(byte[] bytes, int offset, int start, int end, int valueLength, int quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final int readEscaped(byte[] bytes, int offset, int quote, char[] buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONReaderASCII of(Context ctx, String str, byte[] bytes, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONReaderASCII of(Context ctx, InputStream is) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
