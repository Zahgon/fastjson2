package com.alibaba.fastjson2.util;

import java.nio.charset.StandardCharsets;
import static com.alibaba.fastjson2.JSONWriter.Feature.BrowserSecure;
import static com.alibaba.fastjson2.JSONWriter.Feature.EscapeNoneAscii;
import static com.alibaba.fastjson2.util.IOUtils.*;
import static com.alibaba.fastjson2.util.IOUtils.hex4U;
import static com.alibaba.fastjson2.util.JDKUtils.ARRAY_BYTE_BASE_OFFSET;
import static com.alibaba.fastjson2.util.JDKUtils.UNSAFE;

public class StringUtils {

    protected static final long MASK_ESCAPE_NONE_ASCII = EscapeNoneAscii.mask;

    protected static final long MASK_BROWSER_SECURE = BrowserSecure.mask;

    public static int writeLatin1(byte[] bytes, int off, byte[] value, byte quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int writeLatin1Escaped(byte[] bytes, int off, byte[] values, byte quote, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int writeLatin1EscapedRest(char[] chars, int off, byte[] str, int coff, char quote, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int writeUTF16(byte[] bytes, int off, byte[] value, byte quote, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeEscapedChar(byte[] bytes, int off, int c0) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeU4Hex2(byte[] bytes, int off, int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeU4HexU(byte[] bytes, int off, int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeEscapedChar(char[] chars, int off, int c0) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeU4Hex2(char[] chars, int off, int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeU4HexU(char[] chars, int off, int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean escaped(byte[] value, byte quote, long vecQuote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean noneEscaped(long v, long quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class LATIN1 {

        private static final short U2;

        private static final int U4;

        private static final short[] ESCAPED_CHARS;

        static {
            {
                byte[] bytes = "\\u00".getBytes(StandardCharsets.UTF_8);
                U2 = UNSAFE.getShort(bytes, ARRAY_BYTE_BASE_OFFSET);
                U4 = UNSAFE.getInt(bytes, ARRAY_BYTE_BASE_OFFSET);
            }
            {
                char slash = '\\';
                short[] shorts = new short[128];
                shorts['\\'] = (short) (slash | ('\\' << 8));
                shorts['\n'] = (short) (slash | ('n' << 8));
                shorts['\r'] = (short) (slash | ('r' << 8));
                shorts['\f'] = (short) (slash | ('f' << 8));
                shorts['\b'] = (short) (slash | ('b' << 8));
                shorts['\t'] = (short) (slash | ('t' << 8));
                ESCAPED_CHARS = shorts;
            }
        }
    }

    public static final class UTF16 {

        private static final int U2;

        private static final long U4;

        private static final int[] ESCAPED_CHARS;

        static {
            {
                char[] bytes = "\\u00".toCharArray();
                U2 = UNSAFE.getInt(bytes, ARRAY_BYTE_BASE_OFFSET);
                U4 = UNSAFE.getLong(bytes, ARRAY_BYTE_BASE_OFFSET);
            }
            {
                char[] mapping = new char[] { '\\', '\\', '\n', 'n', '\r', 'r', '\f', 'f', '\b', 'b', '\t', 't' };
                char[] buf = { '\\', '\0' };
                int[] shorts = new int[128];
                for (int i = 0; i < mapping.length; i += 2) {
                    buf[1] = mapping[i + 1];
                    shorts[mapping[i]] = IOUtils.getIntUnaligned(buf, 0);
                }
                ESCAPED_CHARS = shorts;
            }
        }
    }
}
