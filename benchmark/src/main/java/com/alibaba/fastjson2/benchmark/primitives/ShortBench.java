package com.alibaba.fastjson2.benchmark.primitives;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONWriter;
import org.openjdk.jmh.infra.Blackhole;

public class ShortBench {

    private static final short[] VALUES;

    static {
        short[] shorts = new short[Short.MAX_VALUE - Short.MIN_VALUE];
        for (int i = 0; i < shorts.length; i++) {
            shorts[i] = (short) (Short.MIN_VALUE + i);
        }
        VALUES = shorts;
    }

    public void utf8(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void utf16(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void bean_jsonBytes(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void bean_jsonStr(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void bean_jsonb(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Bean {

        public short v0;

        public short v1;

        public short v2;

        public short v3;

        public short v4;

        public short v5;

        public short v6;

        public short v7;

        public short v8;

        public short v9;
    }
}
