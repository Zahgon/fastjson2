package com.alibaba.fastjson2.util;

// fnv1a 64
public final class Fnv {

    public static final long MAGIC_HASH_CODE = 0xcbf29ce484222325L;

    public static final long MAGIC_PRIME = 0x100000001b3L;

    public static long hashCode64LCase(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long hashCode64(String... names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long hashCode64(byte[] bytes, int offset, int len, boolean ascii) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long hashCode64UTF8(byte[] bytes, int offset, int len) {
        char[] chars = new char[len];
        int char_len = IOUtils.decodeUTF8(bytes, offset, len, chars);
        return hashCode64(chars, 0, char_len);
    }

    public static long hashCode64(char[] chars, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long hashCode64(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
