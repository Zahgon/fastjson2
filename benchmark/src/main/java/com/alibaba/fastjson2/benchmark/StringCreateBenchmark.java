package com.alibaba.fastjson2.benchmark;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.lang.invoke.*;
import java.lang.reflect.Field;
import java.util.concurrent.TimeUnit;
import java.util.function.BiFunction;
import static com.alibaba.fastjson2.util.JDKUtils.UNSAFE;

public class StringCreateBenchmark {

    static final BiFunction<char[], Boolean, String> STRING_CREATOR = getStringCreator();

    static final char[] chars = new char[128];

    static long valueOffset;

    static {
        try {
            Field field = String.class.getDeclaredField("value");
            field.setAccessible(true);
            valueOffset = UNSAFE.objectFieldOffset(field);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    public static BiFunction<char[], Boolean, String> getStringCreator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String creator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String newString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String unsafe() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void creator_benchmark() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void new_benchmark() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Test
    public void test_benchmark() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
