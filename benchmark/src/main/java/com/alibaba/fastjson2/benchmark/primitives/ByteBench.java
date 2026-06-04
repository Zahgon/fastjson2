package com.alibaba.fastjson2.benchmark.primitives;

import com.alibaba.fastjson2.JSONWriter;
import org.openjdk.jmh.infra.Blackhole;

public class ByteBench {

    private static final byte[] VALUES;

    static {
        byte[] bytes = new byte[Byte.MAX_VALUE - Byte.MIN_VALUE];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (Byte.MIN_VALUE + i);
        }
        VALUES = bytes;
    }

    public void utf8(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void utf16(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void jsonb(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
