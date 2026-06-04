package com.alibaba.fastjson2.benchmark;

import com.alibaba.fastjson2.benchmark.eishay.EishayParseStringPretty;
import org.apache.commons.io.IOUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;

public class SpaceCheckBenchmark {

    static String str;

    static char[] chars;

    static final long SPACE = (1L << ' ') | (1L << '\n') | (1L << '\r') | (1L << '\f') | (1L << '\t') | (1L << '\b');

    static {
        try {
            InputStream is = EishayParseStringPretty.class.getClassLoader().getResourceAsStream("data/eishay.json");
            str = IOUtils.toString(is, "UTF-8");
            chars = str.toCharArray();
        } catch (Throwable ex) {
            ex.printStackTrace();
        }
    }

    @Benchmark
    public void spaceBitAnd(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void spaceOr(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void spaceOrPreCheck(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void CharacterIsWhitespace(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void spaceSwitch(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
