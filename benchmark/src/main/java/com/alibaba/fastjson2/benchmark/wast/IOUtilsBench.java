package com.alibaba.fastjson2.benchmark.wast;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.util.concurrent.TimeUnit;

public class IOUtilsBench {

    static byte[] bytes;

    static char[] chars;

    static String str;

    static {
        StringBuilder buf = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            buf.append(12345678);
        }
        str = buf.toString();
        bytes = str.getBytes();
        chars = str.toCharArray();
    }

    @Benchmark
    public void digit4(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
