package com.alibaba.fastjson2.benchmark.fastcode;

import com.alibaba.fastjson2.util.NumberUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.util.concurrent.TimeUnit;

public class DoubleToString {

    static double d = 0.6730586701548151D;

    static float f = 0.98163563F;

    @Benchmark
    public void jdk(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void ryu(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void jdkFloat(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void ryuFloat(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
