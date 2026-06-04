package com.alibaba.fastjson2.benchmark.fastcode;

import com.alibaba.fastjson2.util.JDKUtils;
import java.util.UUID;
import static com.alibaba.fastjson2.util.JDKUtils.LATIN1;
import static com.alibaba.fastjson2.util.JDKUtils.UTF16;

public class UUIDUtils {

    static final char[] HEX256;

    static {
        HEX256 = new char[256];
        for (int i = 0; i < 256; i++) {
            int hi = (i >> 4) & 15;
            int lo = i & 15;
            HEX256[i] = (char) (((hi < 10 ? '0' + hi : 'a' + hi - 10) << 8) + (lo < 10 ? '0' + lo : 'a' + lo - 10));
        }
    }

    public static String fastUUID(UUID uuid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String fastUUID2(UUID uuid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String fastUUID(long lsb, long msb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String fastUUID(long lo, long hi, boolean COMPACT_STRINGS) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final int HI_BYTE_SHIFT = 0;

    static final int LO_BYTE_SHIFT = 8;

    static void putChar(byte[] val, int index, int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
